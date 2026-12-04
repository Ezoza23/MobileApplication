package com.example.notes

import java.util.concurrent.atomic.AtomicInteger
import javax.inject.Inject
import javax.inject.Singleton
import dagger.hilt.android.scopes.ActivityRetainedScoped
import dagger.hilt.android.scopes.ViewModelScoped

private val counter = AtomicInteger(0)

class NoScope @Inject constructor() {
    val id = counter.incrementAndGet()

    init {
        println("NoScope created: $id")
    }
}

@Singleton
class SingletonObject @Inject constructor() {
    val id = counter.incrementAndGet()

    init {
        println("SingletonObject created: $id")
    }
}

@ActivityRetainedScoped
class RetainedObject @Inject constructor() {
    val id = counter.incrementAndGet()

    init {
        println("RetainedObject created: $id")
    }
}

@ViewModelScoped
class ViewModelObject @Inject constructor() {
    val id = counter.incrementAndGet()

    init {
        println("ViewModelObject created: $id")
    }
}

@HiltViewModel
class MainViewModel @Inject constructor(
    val noScope: NoScope,
    val singleton: SingletonObject,
    val retained: RetainedObject,
    val viewModelObject: ViewModelObject
) : ViewModel()