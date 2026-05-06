package org.example

class Game {
    private var score = 0
    private val rolls = IntArray(21)
    private var currentRoll = 0

    fun roll(pins: Int) {
        score += pins
        rolls[currentRoll++] = pins
    }

    fun score(): Int {
        var score = 0
        var frameIndex = 0
        for (frame in 0 until 10) {
            if (rolls[frameIndex] == 10) { //strike
                score += 10 + rolls[frameIndex+1] + rolls[frameIndex+2]
                frameIndex++
            }
            else if (isSpare(frameIndex)) {
                score += 10 + rolls[frameIndex + 2]
                frameIndex += 2
            } else {
                score += rolls[frameIndex] + rolls[frameIndex + 1]
                frameIndex += 2
            }
        }
        return score
    }

    fun isSpare(frameIndex: Int): Boolean {
        return rolls[frameIndex] + rolls[frameIndex + 1] == 10
    }
}