package com.example.qa_demo

import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import org.junit.Rule
import org.junit.Test
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GorselDemoTest {
    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun uygulama_otomatik_test_ediliyor() {
        onView(withId(R.id.editTextInside)).perform(typeText("Android"), closeSoftKeyboard())
        onView(withId(R.id.calculateButton)).perform(click())
        onView(withId(R.id.resultText)).check(matches(withText("Karakter Sayısı: 7")))
    }
}