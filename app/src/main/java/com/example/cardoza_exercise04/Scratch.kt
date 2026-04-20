package com.example.cardoza_exercise04

data class User(val username: String, var score: Int)

data class Alien(var name: String?, var age: Int?)

fun main() {
    val name = "Shem"
    var age = 20
    age += 1
    println("My name is $name and I am $age years old.")

    val greeting = greetUser(name)
    println(greeting)

    var nickname: String? = null
    println(nickname?.length)

    nickname = "Shemy"
    println(nickname?.length)

    for (i in 1..5) {
        println(i)
    }

    val users = listOf(
        User("Alice", 100),
        User("Bob", 150),
        User("Charlie", 200)
    )

    for (user in users) {
        println("User: ${user.username}, Score: ${user.score}")
    }

    // Testing Vowel Shift
    val word = "pop"
    println("Original: $word, Shifted: ${word.vowelShift()}")
    
    val word2 = "level"
    println("Original: $word2, Shifted: ${word2.vowelShift()}")

    // Testing Alternating Sum
    val numbers = listOf(14, 2, 7, 3) 
    println("Numbers: $numbers, Alternating Sum: ${numbers.alternatingSum()}")

    // Testing Stubborn Nullable
    val aliens = listOf(
        Alien(null, 42),      // Case 1: name null, age even
        Alien("Zim", null),   // Case 2: age null, name length 3 (no change)
        Alien("GIRR", null),  // Case 2: age null, name length 4
        Alien(null, 7)        // Case 1: name null, age odd (no change)
    )
    processAliens(aliens)
    println("Processed Aliens: $aliens")

    // Testing Bouncing Sequence
    println("Bouncing Sequence starting from 10:")
    bouncingSequence(10).forEach { println(it) }

    // Testing Palindrome-Weighted Sorting
    val strings = listOf("racecar", "level", "KKK", "ABC", "kayak")
    val sortedStrings = strings.palindromeWeightedSort()
    println("Original: $strings")
    println("Sorted: $sortedStrings")

    // Testing Chrono Decoder
    val decoderInput = "A+3, C-2, B*2"
    println("Decoder Input: $decoderInput, Result: ${chronoDecoder(decoderInput)}")
}

fun greetUser(name: String): String {
    return "Hello, $name!"
}

fun processAliens(aliens: List<Alien>) {
    for (alien in aliens) {
        val currentAge = alien.age
        val currentName = alien.name

        if (currentName == null && currentAge != null && currentAge % 2 == 0) {
            alien.name = "Zog-$currentAge"
        } else if (currentAge == null && currentName != null && currentName.length == 4) {
            alien.age = currentName[0].code
        }
    }
}

fun String.vowelShift(): String {
    if (this.length % 2 == 0) return this

    val vowels = "aeiouAEIOU"
    fun isVowel(c: Char) = c in vowels
    fun isConsonant(c: Char) = c.isLetter() && c !in vowels

    val res = StringBuilder()
    var i = 0
    while (i < this.length) {
        if (i <= this.length - 3) {
            val c1 = this[i]
            val v = this[i + 1]
            val c2 = this[i + 2]

            if (isVowel(v) && isConsonant(c1) && c1.lowercaseChar() == c2.lowercaseChar()) {
                val block = "${c1}${v.uppercaseChar()}${c2}"
                res.append(block).append(block)
                i += 3
                continue
            }
        }
        res.append(this[i])
        i++
    }
    return res.toString()
}

fun List<Int>.alternatingSum(): Int {
    var total = 0
    this.forEachIndexed { index, i ->
        var num = i
        if (num % 7 == 0) {
            num = num.toString().filter { it.isDigit() }.sumOf { it.digitToInt() }
        }
        
        if (index % 2 == 0) {
            total += num
        } else {
            total -= num
        }
    }
    return total
}

fun List<String>.palindromeWeightedSort(): List<String> {
    fun countPalindromicSubstrings(s: String): Int {
        var count = 0
        for (i in 0 until s.length) {
            for (j in i + 3..s.length) {
                val sub = s.substring(i, j)
                if (sub == sub.reversed()) {
                    count++
                }
            }
        }
        return count
    }

    return this.sortedWith(
        compareBy<String> { str ->
            val count = countPalindromicSubstrings(str)
            if (str.isEmpty()) 0.0 else count.toDouble() / str.length
        }.thenBy { str ->
            str.count { it == 'K' }
        }
    )
}

fun bouncingSequence(n: Int): Sequence<Long> = sequence {
    var current = n.toLong()
    var count = 1
    val history = mutableListOf<Long>()
    
    while (true) {
        yield(current)
        if (current % 13 == 0L && current != 0L) break
        
        if (count % 5 == 4) {
            history.add(current)
            val sum = history.sum()
            current = sum
            history.clear()
        } else {
            history.add(current)
            current = if (current % 2 == 0L) current / 2 else current * 3 + 1
        }
        count++
    }
}

fun chronoDecoder(input: String): Map<Char, Int> {
    val operations = input.split(", ").mapNotNull {
        val regex = "([A-Z])([+\\-*/])(\\d+)".toRegex()
        val matchResult = regex.find(it)
        if (matchResult != null) {
            val (variable, operator, value) = matchResult.destructured
            Triple(variable[0], operator[0], value.toInt())
        } else null
    }

    val variables = operations.map { it.first }.distinct().sorted()
    val values = variables.associateWith { 1 }.toMutableMap()

    for (v in variables) {
        val varOps = operations.filter { it.first == v }
        for (op in varOps) {
            val currentVal = values[v] ?: 1
            val modifier = op.third
            values[v] = when (op.second) {
                '+' -> currentVal + modifier
                '-' -> currentVal - modifier
                '*' -> currentVal * modifier
                '/' -> if (modifier != 0) currentVal / modifier else currentVal
                else -> currentVal
            }
        }
    }

    return values
}
