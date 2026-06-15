package com.rdiallo.kata.fractions

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.property.Arb
import io.kotest.property.arbitrary.filter
import io.kotest.property.arbitrary.flatMap
import io.kotest.property.arbitrary.int
import io.kotest.property.arbitrary.map
import io.kotest.property.checkAll

class FractionTest : StringSpec({

    "4/7 + 2/7 should be 6/7" {
        Fraction(4, 7) + Fraction(2, 7) shouldBe Fraction(6, 7)
    }

    "4/7 - 2/7 should be 2/7" {
        Fraction(4, 7) - Fraction(2, 7) shouldBe Fraction(2, 7)
    }

    "4/7 * 2/7 should be 8/49" {
        Fraction(4, 7) * Fraction(2, 7) shouldBe Fraction(8, 49)
    }

    "4/7 / 2/7 should be 2" {
        (Fraction(4, 7) / Fraction(2, 7)).toString() shouldBe "2"
        (Fraction(4, 7) / Fraction(2, 7)) shouldBe Fraction(2, 1)
    }

    "Addition should be commutative" {
        checkAll(Arbs.fraction, Arbs.fraction) { f1, f2 ->
            f1 + f2 shouldBe f2 + f1
        }
    }

    "Multiplication should be commutative" {
        checkAll(Arbs.fraction, Arbs.fraction) { f1, f2 ->
            f1 * f2 shouldBe f2 * f1
        }
    }

    "Addition identity (0/1)" {
        checkAll(Arbs.fraction) { f ->
            f + Fraction(0, 1) shouldBe f
        }
    }

    "Multiplication identity (1/1)" {
        checkAll(Arbs.fraction) { f ->
            f * Fraction(1, 1) shouldBe f
        }
    }

    "Fraction should be simplified automatically" {
        Fraction(2, 4) shouldBe Fraction(1, 2)
        Fraction(10, 20) shouldBe Fraction(1, 2)
        Fraction(3, 9) shouldBe Fraction(1, 3)
        Fraction(-1, -1) shouldBe Fraction(1, 1)
        Fraction(1, -1) shouldBe Fraction(-1, 1)
    }
})

object Arbs {
    val fraction = Arb.int(-10000, 10000).flatMap { n ->
        Arb.int(-10000, 10000).filter { it != 0 }.map { d ->
            Fraction(n, d)
        }
    }
}
