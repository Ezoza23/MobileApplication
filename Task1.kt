interface{
    fun start():Boolean
}

class PetrolEngine: Engine{
    override fun start(): Boolean{return true}
}

class HardCar(){
    private val engine=PetrolEngine()
    fun startCar(): Boolean{
        return engine.start()
    }
}

class Car(private val engine:PetrolEngine){
    fun startCar(){
        return engine.start()
    }
}

class FakeEngine:Engine{
    override fun start(): Boolean{
        return false
    }
}
