// task 1 stuff
open class Transport {
    companion object {
        private var totalTransportAmount: Int = 0

        fun getTransportAmount():Int {
            return totalTransportAmount
        }
    }

    protected var maxDistance = 0
    protected var maxCargo = 0
    protected var brand = ""

    init {
        totalTransportAmount++
    }

    fun loadCargo(cargoAmount: Int) {
        if (cargoAmount < 0) {
            println("Cargo amount ($cargoAmount) needs to be a positive number!")
            return
        }

        if (cargoAmount <= maxCargo) {
            println("$brand loaded $cargoAmount kg of cargo.")
        } else {
            println("$brand can not load $cargoAmount kg of cargo, way too much!")
        }
    }
}

class Car(carBrand: String) : Transport() {
    companion object {
        private var totalCarAmount: Int = 0

        fun getCarAmount():Int {
            return totalCarAmount
        }
    }

    init {
        brand = carBrand
        maxDistance = 500
        maxCargo = 5000
        totalCarAmount++
    }

    fun drive(distance: Int) {
        if (distance < 0) {
            println("Distance ($distance) needs to be a positive number!")
            return
        }

        if (distance <= maxDistance) {
            println("$brand drove $distance km.")
        } else {
            println("$brand can not drive $distance km, way too much!")
        }
    }
}

class Plane(planeBrand: String) : Transport() {
    companion object {
        private var totalPlaneAmount: Int = 0

        fun getPlaneAmount():Int {
            return totalPlaneAmount
        }
    }

    init {
        brand = planeBrand
        maxDistance = 10000
        maxCargo = 100000
        totalPlaneAmount++
    }

    fun fly(distance: Int) {
        if (distance < 0) {
            println("Distance ($distance) needs to be a positive number!")
            return
        }

        if (distance <= maxDistance) {
            println("$brand flew $distance km.")
        } else {
            println("$brand can not fly $distance km, way too much!")
        }
    }
}

// task 2 stuff
class Employee(
        private val name: String,
        private val jobPosition: String,
        private val email: String,
        private val phoneNumber: String,
        private val pay: Float,
        private val age: Int
) {
    // secondary constructor
    constructor(name: String, jobPosition: String, email: String, phoneNumber: String, age: Int) : this(name, jobPosition, email, phoneNumber, 0.0f, age)

    fun printInfo() {
        println("Full Name: $name")
        println("Job Position/Title: $jobPosition")
        println("Email: $email")
        println("Phone Number: $phoneNumber")
        if (pay > 0)
            println("Pay: $pay")
        println("Age: $age")
    }

    // create getters
    fun getName(): String {
        return name
    }
    fun getJobPosition(): String {
        return jobPosition
    }
    fun getEmail(): String {
        return email
    }
    fun getPhoneNumber(): String {
        return phoneNumber
    }
    fun getPay(): Float {
        return pay
    }
    fun getAge(): Int {
        return age
    }
}

fun main() {
    println("Starting task 1")
    val car = Car("Car")
    car.loadCargo(100)
    car.loadCargo(50000)
    car.loadCargo(-100)

    car.drive(100)
    car.drive(50000)
    car.drive(-100)
    println()

    val plane = Plane("Plane")
    plane.loadCargo(500)
    plane.loadCargo(1000000)
    plane.loadCargo(-500)

    plane.fly(500)
    plane.fly(1000000)
    plane.fly(-500)
    println()

    println("Amount of total transports created: ${Transport.getTransportAmount()}")
    println("Amount of car transports created: ${Car.getCarAmount()}")
    println("Amount of plane transports created: ${Plane.getPlaneAmount()}")
    println("Finished task 1\n")

    println("Starting task 2")
    val employee1 = Employee("Name 1", "CEO", "email@one.com", "+100000000", 100000f, 90)
    val employee2 = Employee("Name 2", "Janitor", "email@two.com", "+485861988", 10f, 65)
    val employee3 = Employee("Name 3", "Assistant", "email@three.com", "+249582205", 18)
    val employee4 = Employee("Name 4", "Manager", "email@four.com", "+374572430", 35000f, 24)
    val employee5 = Employee("Name 5", "Senior Manager", "email@five.com", "+741218407", 50000f, 52)

    val employeeArray: Array<Employee> = arrayOf(employee1, employee2, employee3, employee4, employee5)

    employeeArray.forEach {
        if (it.getAge() > 40) {
            it.printInfo()
            println()
        }
    }

    println("Finished task 2")
}