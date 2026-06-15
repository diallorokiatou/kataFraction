package com.rdiallo.kata.fractions

import kotlin.math.abs

data class Fraction(val numerator: Int, val denominator: Int) {
    init {
        require(denominator != 0) { "Denominator cannot be zero" }
    }

    private val simplified: Pair<Int, Int> by lazy {
        val common = gcd(abs(numerator), abs(denominator))
        val sign = if (denominator < 0) -1 else 1
        Pair((numerator / common) * sign, (denominator / common) * sign)
    }

    val simplifiedNumerator: Int get() = simplified.first
    val simplifiedDenominator: Int get() = simplified.second

    operator fun plus(other: Fraction): Fraction {
        return Fraction(
            this.simplifiedNumerator * other.simplifiedDenominator + other.simplifiedNumerator * this.simplifiedDenominator,
            this.simplifiedDenominator * other.simplifiedDenominator
        )
    }

    operator fun minus(other: Fraction): Fraction {
        return Fraction(
            this.simplifiedNumerator * other.simplifiedDenominator - other.simplifiedNumerator * this.simplifiedDenominator,
            this.simplifiedDenominator * other.simplifiedDenominator
        )
    }

    operator fun times(other: Fraction): Fraction {
        return Fraction(
            this.simplifiedNumerator * other.simplifiedNumerator,
            this.simplifiedDenominator * other.simplifiedDenominator
        )
    }

    operator fun div(other: Fraction): Fraction {
        require(other.numerator != 0) { "Cannot divide by zero" }
        return Fraction(
            this.simplifiedNumerator * other.simplifiedDenominator,
            this.simplifiedDenominator * other.simplifiedNumerator
        )
    }

    override fun toString(): String {
        return if (simplifiedDenominator == 1) "$simplifiedNumerator" else "$simplifiedNumerator/$simplifiedDenominator"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Fraction) return false
        return this.simplifiedNumerator == other.simplifiedNumerator && this.simplifiedDenominator == other.simplifiedDenominator
    }

    override fun hashCode(): Int {
        var result = simplifiedNumerator
        result = 31 * result + simplifiedDenominator
        return result
    }

    companion object {
        private fun gcd(a: Int, b: Int): Int {
            var x = a
            var y = b
            while (y != 0) {
                val temp = y
                y = x % y
                x = temp
            }
            return x
        }
    }
}
