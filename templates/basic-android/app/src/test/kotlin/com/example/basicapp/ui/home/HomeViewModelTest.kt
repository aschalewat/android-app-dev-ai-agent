package com.example.basicapp.ui.home

import org.junit.Assert.assertEquals
import org.junit.Test

class HomeViewModelTest {
    @Test fun onNameChanged_updatesState() {
        val vm = HomeViewModel()
        vm.onNameChanged("Ada")
        assertEquals("Ada", vm.state.value.name)
    }
}
