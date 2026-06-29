package com.kidsnutrition.engine

import com.kidsnutrition.domain.model.HabitCategory
import com.kidsnutrition.domain.model.HabitLesson

object NutritionLessonBank {

    val all: List<HabitLesson> = listOf(
        lesson(1, "Food Groups", "🍽️", "⭐",
            listOf(
                "Healthy food comes in five main groups.",
                "Grains, fruits, vegetables, protein, and dairy help us grow.",
                "Eating from each group keeps our body strong.",
                "A colorful plate has many nutrients.",
                "Learn the groups to eat well every day!"
            ),
            "How many main food groups are there?",
            listOf("Five", "Two", "Ten", "One"), 0),
        lesson(2, "Balanced Plate", "🥗", "🍎",
            listOf(
                "Half your plate should be fruits and vegetables.",
                "One quarter is grains like rice or roti.",
                "One quarter is protein like dal, eggs, or paneer.",
                "A small portion of dairy completes the meal.",
                "A balanced plate gives steady energy!"
            ),
            "What should fill half your plate?",
            listOf("Fruits and vegetables", "Only sweets", "Only chips", "Nothing"), 0),
        lesson(3, "Vitamins", "💊", "🍊",
            listOf(
                "Vitamins are tiny helpers in our food.",
                "Vitamin C in oranges keeps gums healthy.",
                "Vitamin A in carrots helps our eyes.",
                "Sunlight helps our body make vitamin D.",
                "Eat a rainbow of fruits for vitamins!"
            ),
            "Which fruit is rich in vitamin C?",
            listOf("Orange", "Candy", "Chips", "Soda"), 0),
        lesson(4, "Protein", "🥚", "💪",
            listOf(
                "Protein builds strong muscles and hair.",
                "Dal, eggs, milk, and nuts have protein.",
                "Growing children need protein every day.",
                "Protein repairs our body after play.",
                "Strong bodies love healthy protein!"
            ),
            "Which food has protein?",
            listOf("Eggs and dal", "Only sugar", "Only oil", "Candy"), 0),
        lesson(5, "Water", "💧", "🚰",
            listOf(
                "Water is the best drink for our body.",
                "We need water to think, play, and digest food.",
                "Drink water when you wake up and after play.",
                "Juice and soda have too much sugar.",
                "Stay hydrated and feel fresh!"
            ),
            "What is the healthiest drink?",
            listOf("Water", "Cola", "Energy drink", "Thick shake daily"), 0),
        lesson(6, "Junk Food", "🍟", "⚠️",
            listOf(
                "Junk food like chips and burgers tastes good but harms health.",
                "Too much junk causes tummy aches and cavities.",
                "Eat junk only sometimes, not every day.",
                "Homemade snacks are better choices.",
                "Treat your body with real food!"
            ),
            "How often should we eat junk food?",
            listOf("Only sometimes", "Every meal", "All day", "Never eat real food"), 0),
        lesson(7, "Breakfast", "🌅", "🥣",
            listOf(
                "Breakfast breaks the overnight fast.",
                "It gives energy for school and play.",
                "Try idli, paratha, eggs, or fruit.",
                "Skipping breakfast makes you tired.",
                "A good morning meal starts a great day!"
            ),
            "Why is breakfast important?",
            listOf("It gives morning energy", "It is boring", "Only adults need it", "It is bad"), 0),
        lesson(8, "Lunchbox", "🍱", "📦",
            listOf(
                "A smart lunchbox has variety and color.",
                "Pack roti, rice, vegetables, and fruit.",
                "Avoid leaking messy foods in your bag.",
                "A small treat is fine once in a while.",
                "A neat lunchbox keeps food safe!"
            ),
            "What makes a healthy lunchbox?",
            listOf("Variety of real foods", "Only candy", "Only soda", "Empty box"), 0),
        lesson(9, "Hygiene", "🧼", "✨",
            listOf(
                "Wash hands before eating every time.",
                "Clean utensils keep germs away.",
                "Cover food to keep flies off.",
                "Eat at a clean table, not on the floor.",
                "Clean habits protect your tummy!"
            ),
            "When should you wash hands before eating?",
            listOf("Every time before meals", "Never", "Once a year", "Only at night"), 0),
        lesson(10, "Exercise", "🏃", "❤️",
            listOf(
                "Exercise makes heart and muscles strong.",
                "Running, cycling, and dancing count as exercise.",
                "Play outdoors for at least one hour daily.",
                "Exercise plus good food keeps you fit.",
                "Move your body and feel happy!"
            ),
            "How does exercise help?",
            listOf("Makes you strong and healthy", "Makes you weak", "Replaces food", "Is useless"), 0),
        lesson(11, "Teeth", "🦷", "😁",
            listOf(
                "Teeth need brushing twice a day.",
                "Sugary snacks cause cavities.",
                "Crunchy fruits like apples clean teeth.",
                "Visit the dentist for checkups.",
                "A bright smile loves clean teeth!"
            ),
            "How often should you brush teeth?",
            listOf("Twice a day", "Once a month", "Never", "Only on holidays"), 0),
        lesson(12, "Healthy Snacks", "🥜", "🍌",
            listOf(
                "Healthy snacks bridge hunger between meals.",
                "Try nuts, bananas, sprouts, or yogurt.",
                "Avoid packaged snacks with too much salt.",
                "Share snacks with friends at school.",
                "Smart snacks keep energy steady!"
            ),
            "Which is a healthy snack?",
            listOf("Banana or nuts", "Only chips", "Only candy", "Soda"), 0)
    )

    fun byId(id: Int): HabitLesson = all.first { it.id == id }
    fun byIndex(index: Int): HabitLesson = all[index.coerceIn(0, all.lastIndex)]

    private fun lesson(
        id: Int, title: String, emoji: String, stickerReward: String,
        storyLines: List<String>, quizQuestion: String,
        options: List<String>, correctIndex: Int
    ) = HabitLesson(
        id = id, title = title, category = HabitCategory.HABIT,
        storyLines = storyLines, emoji = emoji,
        quizQuestion = quizQuestion, quizOptions = options,
        quizCorrectIndex = correctIndex, stickerReward = stickerReward
    )
}
