package com.dyna.studenthub.domain

object ProfileValidation {
    fun parseCents(value: String): Long? = Money.parseEuroToCents(value)
}
