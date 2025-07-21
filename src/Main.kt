
fun generateStudentReport(scores: Map<String, Int>) {
    if (scores.isEmpty()) {
        println("No student data available.")
        return
    }

    scores.filter { it.value >= 60 }
        .map { "${it.key}: ${it.value}" }
        .forEach { println(it) }
}
fun main() {

    val studentNames = listOf("Mohamed", "Laila", "Nour", "Karim", "Malak")

    val studentScores = mutableMapOf(
        "Mohamed" to 85,
        "Laila" to 72,
        "Nour" to 95,
        "Karim" to 55,
        "Malak" to 88
    )


    val graduatedStudents = setOf("Omar")

    println("Student Names: $studentNames")
    println("Student Scores: $studentScores")
    println("Graduated Students: $graduatedStudents")

    println("\nStudent scores (excluding graduates):")

    for (name in studentNames) {

        if (name in graduatedStudents) continue


        val score = studentScores[name]


        println("$name scored $score")
    }

    println("\nUppercase Student Names:")
    studentNames.map { it.uppercase() }
        .forEach { println(it) }

    println("\nStudents with scores > 80:")
    studentScores.filter { it.value > 80 }
        .map { "${it.key}: ${it.value}" }
        .forEach { println(it) }

    val totalScore = studentScores.values.reduce { acc, score -> acc + score }
    println("\nTotal Score of All Students: $totalScore")

    val formattedScores = studentScores.entries.fold("") { acc, entry ->
        if (acc.isEmpty()) "${entry.key}: ${entry.value}"
        else "$acc | ${entry.key}: ${entry.value}"
    }
    println("Formatted String: $formattedScores")

    println("\n📋 Passed Students Report:")
    generateStudentReport(studentScores)
}