package com.hellotractor.notes.data

import com.hellotractor.notes.domain.NotesRepository
import com.hellotractor.notes.domain.model.Note
import com.google.gson.Gson
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*


class NotesRepositoryImpl(
    private val client: OkHttpClient = OkHttpClient(),
    private val gson: Gson = Gson(),
    private val endpoint: String = "getNoteAPI"
) : NotesRepository {

    override suspend fun getNotes(): List<Note> = withContext(Dispatchers.IO) {
        // For offline / demo mode return a local dump of notes.
        // The original network fetch is below

        val now = System.currentTimeMillis()
        val samples = listOf(
            Note(id = "1", title = "Green Valley Farm", category = "Dairy", dateCreated = now - 1000L * 60 * 60 * 24, content = "Notes about cows"),
            Note(id = "2", title = "Sunny Acres", category = "Vegetables", dateCreated = now - 1000L * 60 * 60 * 24 * 2, content = "Tomatoes and peppers"),
            Note(id = "3", title = "Blue Lake Orchards", category = "Fruits", dateCreated = now - 1000L * 60 * 60 * 24 * 7, content = "Apple orchard notes"),
            Note(id = "4", title = "Hilltop Ranch", category = "Livestock", dateCreated = now - 1000L * 60 * 60 * 24 * 30, content = "Sheep and goats"),
            Note(id = "5", title = "Willow Herb Garden", category = "Herbs", dateCreated = now - 1000L * 60 * 60 * 6, content = "Basil, mint, and rosemary"),
            Note(id = "6", title = "Riverbend Greenhouse", category = "Vegetables", dateCreated = now - 1000L * 60 * 60 * 24 * 10, content = "Season extension greenhouse"),
            Note(id = "7", title = "Pinecrest Apiary", category = "Apiary", dateCreated = now - 1000L * 60 * 60 * 24 * 60, content = "Honey production"),
            Note(id = "8", title = "Stony Creek Vineyard", category = "Vineyard", dateCreated = now - 1000L * 60 * 60 * 24 * 90, content = "Grapes for wine"),
            Note(id = "9", title = "Maple Hollow", category = "Maple", dateCreated = now - 1000L * 60 * 60 * 24 * 365, content = "Maple syrup operations"),
            Note(id = "10", title = "Dairy Downs", category = "Dairy", dateCreated = now - 1000L * 60 * 60 * 2, content = "Milking schedule and notes")
        )

        // NOTE: previous network implementation (kept for reference):
        /*
        val req = Request.Builder().url(endpoint).get().build()
        client.newCall(req).execute().use { resp ->
            if (!resp.isSuccessful) throw RuntimeException("Failed to fetch notes: ${'$'}{resp.code}")
            val body = resp.body?.string() ?: "[]"

            val json = gson.fromJson(body, JsonElement::class.java)
            val listJson = when {
                json.isJsonArray -> json.asJsonArray
                json.isJsonObject -> {
                    val obj = json.asJsonObject
                    when {
                        obj.has("data") && obj.get("data").isJsonArray -> obj.getAsJsonArray("data")
                        obj.has("notes") && obj.get("notes").isJsonArray -> obj.getAsJsonArray("notes")
                        else -> gson.toJsonTree(emptyList<Note>()).asJsonArray
                    }
                }
                else -> gson.toJsonTree(emptyList<Note>()).asJsonArray
            }

            val notes = mutableListOf<Note>()
            for (elem in listJson) {
                try {
                    val obj = elem.asJsonObject
                    notes.add(parseNoteFromJson(obj))
                } catch (_: Exception) {
                    // skip malformed
                }
            }

            notes
        }
        */

        samples
    }

    private fun parseNoteFromJson(obj: JsonObject): Note {
        val id = safeString(obj, "id") ?: safeString(obj, "_id") ?: UUID.randomUUID().toString()
        val title = safeString(obj, "title") ?: safeString(obj, "name") ?: ""
        val category = safeString(obj, "category") ?: ""
        val content = safeString(obj, "content")

        val dateCreated = when {
            obj.has("dateCreated") && obj.get("dateCreated").isJsonPrimitive -> {
                val prim = obj.get("dateCreated").asJsonPrimitive
                when {
                    prim.isNumber -> prim.asLong
                    prim.isString -> parseDateStringToMillis(prim.asString)
                    else -> System.currentTimeMillis()
                }
            }
            obj.has("createdAt") && obj.get("createdAt").isJsonPrimitive -> {
                val prim = obj.get("createdAt").asJsonPrimitive
                when {
                    prim.isNumber -> prim.asLong
                    prim.isString -> parseDateStringToMillis(prim.asString)
                    else -> System.currentTimeMillis()
                }
            }
            else -> System.currentTimeMillis()
        }

        return Note(
            id = id,
            title = title,
            category = category,
            dateCreated = dateCreated,
            content = content
        )
    }

    private fun safeString(obj: JsonObject, key: String): String? =
        if (obj.has(key) && obj.get(key).isJsonPrimitive) obj.get(key).asString else null

    private fun parseDateStringToMillis(s: String): Long {
        val variants = listOf(
            "yyyy-MM-dd'T'HH:mm:ss'Z'",
            "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",
            "yyyy-MM-dd HH:mm:ss",
            "yyyy-MM-dd"
        )
        for (fmt in variants) {
            try {
                val sdf = SimpleDateFormat(fmt, Locale.US)
                sdf.timeZone = TimeZone.getTimeZone("UTC")
                return sdf.parse(s)?.time ?: continue
            } catch (e: ParseException) {
            } catch (e: Exception) {
            }
        }
        return try {
            s.toLong()
        } catch (e: Exception) {
            System.currentTimeMillis()
        }
    }
}
