import javax.inject.Inject

class C @Inject constructor() {
    init {
        println("Created C")
    }
}

import javax.inject.Inject

class B @Inject constructor(
    val c: C
) {
    init {
        println("Created B")
    }
}

import javax.inject.Inject

class A @Inject constructor(
    val b: B
) {
    init {
        println("Created A")
    }
}

//# Hilt Constructor Injection
//
//## Creation order
//
//1. C was created first.
//2. B was created second because it needs C.
//3. A was created third because it needs B.
//
//The creation order was C, B, A.
//
//## Object comparison
//
//Result: false.
//
//The two injected A fields are different objects because Hilt creates a new instance by default when no scope annotation is specified.
//
//## Conclusion
//
//Hilt automatically creates dependencies in the correct order. Objects are unscoped by default, so separate injection requests can receive different instances.