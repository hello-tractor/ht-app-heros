package com.hellotractor.notes.domain

import com.hellotractor.notes.domain.model.Note
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow


class GetNotesUseCase {
    operator fun invoke(): Flow<List<Note>> = flow {
        delay(1200)

        val now = System.currentTimeMillis()
        val samples = listOf(
            Note(
                id = "1",
                title = "Green Valley Farm",
                category = "Dairy",
                dateCreated = now - 1000L * 60 * 58, // 1 hour ago
                content = "Notes about cows"
            ),
            Note(
                id = "2",
                title = "Sunny Orchards",
                category = "Fruits",
                dateCreated = now - 1000L * 60 * 60 * 24, // 1 day ago
                content = "Apples and pears"
            ),
            Note(
                id = "3",
                title = "Northfield",
                category = "Vegetables",
                dateCreated = now - 1000L * 60 * 10, // 10 minutes ago
                content = "Carrots and beets"
            ),
            Note(
                id = "4",
                title = "Golden Plains",
                category = "Grains",
                dateCreated = now - 1000L * 60 * 60 * 48, // 2 days ago
                content = "Wheat and corn fields."
            ),
            Note(
                id = "5",
                title = "Riverbend Homestead",
                category = "Mixed Produce",
                dateCreated = now - 1000L * 60 * 60 * 72, // 3 days ago
                content = "A little bit of everything: chickens, vegetables, and some fruits."
            ),
            Note(
                id = "6",
                title = "Whispering Pines",
                category = "Forestry",
                dateCreated = now - 1000L * 60 * 60 * 24 * 5, // 5 days ago
                content = "Sustainable timber and maple syrup production."
            ),
            Note(
                id = "7",
                title = "Stony Creek Ranch",
                category = "Livestock",
                dateCreated = now - 1000L * 60 * 60 * 2, // 2 hours ago
                content = "Cattle grazing."
            ),
            Note(
                id = "8",
                title = "Blackwood Apiary",
                category = "Honey",
                dateCreated = now - 1000L * 60 * 60 * 24 * 10, // 10 days ago
                content = "Organic honey production."
            ),
            Note(
                id = "9",
                title = "Sunrise Poultry",
                category = "Poultry",
                dateCreated = now - 1000L * 60 * 30, // 30 minutes ago
                content = "Free-range eggs."
            ),
            Note(
                id = "10",
                title = "Meadowlark Gardens",
                category = "Flowers",
                dateCreated = now - 1000L * 60 * 60 * 6, // 6 hours ago
                content = "Fresh cut flowers."
            ),
            Note(
                id = "11",
                title = "Hilltop Vineyards",
                category = "Grapes",
                dateCreated = now - 1000L * 60 * 60 * 24 * 30, // 1 month ago
                content = "Wine grapes."
            ),
            Note(
                id = "12",
                title = "Azure Fisheries",
                category = "Aquaculture",
                dateCreated = now - 1000L * 60 * 60 * 24 * 4, // 4 days ago
                content = "Freshwater fish farming."
            ),
            Note(
                id = "13",
                title = "Crimson Acres",
                category = "Berries",
                dateCreated = now - 1000L * 60 * 60 * 8, // 8 hours ago
                content = "Strawberries and raspberries."
            ),
            Note(
                id = "14",
                title = "Old Mill Farm",
                category = "Grains",
                dateCreated = now - 1000L * 60 * 60 * 24 * 14, // 2 weeks ago
                content = "Historic farm specializing in heritage wheat."
            ),
            Note(
                id = "15",
                title = "Fuzzy Peach Fields",
                category = "Fruits",
                dateCreated = now - 1000L * 60 * 60 * 5, // 5 hours ago
                content = "Peach orchard."
            ),
            Note(
                id = "16",
                title = "Grandview Stables",
                category = "Equestrian",
                dateCreated = now - 1000L * 60 * 60 * 24 * 60, // 2 months ago
                content = "Horse breeding and training."
            ),
            Note(
                id = "17",
                title = "The Fungi Farm",
                category = "Mushrooms",
                dateCreated = now - 1000L * 60 * 60 * 12, // 12 hours ago
                content = "Gourmet mushroom cultivation."
            ),
            Note(
                id = "18",
                title = "Verdant Pastures",
                category = "Livestock",
                dateCreated = now - 1000L * 60 * 60 * 24 * 7, // 1 week ago
                content = "Sheep for wool and meat."
            ),
            Note(
                id = "19",
                title = "Sprout Valley",
                category = "Vegetables",
                dateCreated = now - 1000L * 60 * 60 * 3, // 3 hours ago
                content = "Organic microgreens and sprouts."
            ),
            Note(
                id = "20",
                title = "Iron Kettle Farm",
                category = "Mixed Produce",
                dateCreated = now - 1000L * 60 * 60 * 24 * 20, // 20 days ago
                content = "Pumpkins and seasonal gourds."
            ),
            Note(
                id = "21",
                title = "Bluebell Creamery",
                category = "Dairy",
                dateCreated = now - 1000L * 60 * 60 * 9, // 9 hours ago
                content = "Artisanal cheese and ice cream."
            ),
            Note(
                id = "22",
                title = "Windy Ridge Alpacas",
                category = "Fiber",
                dateCreated = now - 1000L * 60 * 60 * 24 * 90, // 3 months ago
                content = "Alpaca fiber for yarn."
            ),
            Note(
                id = "23",
                title = "Cider House Rules",
                category = "Fruits",
                dateCreated = now - 1000L * 60 * 60 * 24 * 8, // 8 days ago
                content = "Apple orchard focused on cider production."
            ),
            Note(
                id = "24",
                title = "The Herbalist's Nook",
                category = "Herbs",
                dateCreated = now - 1000L * 60 * 60 * 4, // 4 hours ago
                content = "Culinary and medicinal herbs."
            ),
            Note(
                id = "25",
                title = "Twin Oaks Farm",
                category = "Vegetables",
                dateCreated = now - 1000L * 60 * 60 * 24 * 12, // 12 days ago
                content = "Focus on heirloom tomatoes and peppers."
            )
        )

        emit(samples)
    }
}
