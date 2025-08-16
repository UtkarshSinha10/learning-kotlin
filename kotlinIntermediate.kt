//     // APPLY SCOPE 
    
//     class Client() {
//         var token: String? = null
//         fun connect() = println("connected")
//         fun authenticate() = println("authenticated")
//         fun getData(): String = "Mock Data"
//     }
    
//     val client = Client().apply{
//         token= "tokennnn"
//         connect()
//         authenticate()
        
//     }


// RUN SCOPE 

// val client : Client = Client().apply{
//     token= "tokemmmmmmm"
// }


fun main() {
//     val kotlin = "🙂"
//     println(kotlin)
    
//     INTERMEDIATE KOTLIN
    
    //receiver object -> what the funciton is called on(we share data)
//     val readOnlyShapes = listOf("triangle", "circle")
//     println("FIrst item is ${readOnlyShapes.first()}")// readOnlyShapes  variable is revceiver
    
    // type of receiver object
    // here String is extended class , also called as Receiver Type
    // bold is extension funciton
    // .bold return type is string
    // "hello" and enstance of string is reciever object
//     fun String.bold() : String = "<b>$this</b>"
//     println("using string.bold -> ${"hello".bold()}")
    
//     Extension Oriented Design - extension fuinctions separated the core functionality from useful but nonessential feature
// 	class HttpClient{
//         fun request(method: String, url: String, headers: Map<String, String>) :HttpResponse {
//             // network code
//         }
//     }
// fun HttpCLient.get(url: String) : HttpResponse = request("GET", url , emptyMap())

	
    // SCOPE FUNCTIONS - global and local scopes
    // kotlin have 5 scope functions -> let apply run also with
    // each scope takes lambda expression and return obj or lambda exp
    
//     // LET SCOPE FUN -handled potnetial null variable carefully 
//     fun sendNotification(recipientAddress: String): String {
//     println("Yo $recipientAddress!")
//     	return "Notification sent!"
//     }

//     fun getNextAddress(): String {
//         return "sebastian@jetbrains.com"
// 	}
    
//     val address : String? = getNextAddress()
//     val confirm = address?.let{
//         sendNotification(it)
//     }
    
    
    
    // APPLY SCOPE  FUN to the top-> creating instance with right initalization 
    //Use the apply scope function to initialize objects, 
    //like a class instance, at the time of creation
    // rather than later on in your code
//     client.getData()
    
    
    
// //      RUN SCOPE FUN
// // 		to the top client initialised
//     //Similar to apply, you can use the run scope function to initialize an object,
//     // but it's better to use run to initialize an object at a specific moment in your code 
//     // and immediately compute a result.
//    //Creates a temporary scope within the run scope function 
//    //so that you don't have to explicitly refer to the client instance 
//    //when accessing its properties or functions. 
//     val result : String = client.run ({
//         connect()
//         authenticate()
//         getData()
//     })
    
    
//     // ALSO SCOPE FUN
//     //Creates a temporary scope within the also scope function
//     // so that you don't have to explicitly refer to the medals variable
//     //  when using it as a function parameter.
//     val medals : List<String> = listOf("gold", "SilvER", "BrOnze")
//     val reversedLongUppercaseMedals: List<String> = medals
//         .map{it-> it.uppercase()}
//         .also{println(it)}
//         .filter{it->it.length>4}
//         .also{println(it)}
//         .reversed()
//     println(reversedLongUppercaseMedals)
    
    
    
//     // WITH is not an extension functions
// //     Use the with scope function 
// //     when you want to call multiple functions on an object.

// 	class Canvas {
//     	fun rect(x: Int, y: Int, w: Int, h: Int): Unit = println("$x, $y, $w, $h")
//     	fun circ(x: Int, y: Int, rad: Int): Unit = println("$x, $y, $rad")
//     	fun text(x: Int, y: Int, str: String): Unit = println("$x, $y, $str")
// 	}
    
    
//     val mainMonitorSecondaryBufferBackedCanvas = Canvas()
// 	with(mainMonitorSecondaryBufferBackedCanvas) {
//         text(10,10,"FOO")
//         rect(20,10,100,44)
//         circ(40,50,23)
//         text(40,33,"BAR")
//         circ(90, 110, 40)
//         text(35, 55, "World")
//         rect(120, 140, 200, 75)
//         circ(160, 180, 55)
//         text(50, 70, "Kotlin")

//     }
    
    
//     LAMBDA EXP with RECEIVERs
//     Lambda expressions with receiver are also known as function literals with receiver.
// 	MutableList<Int>.()->Unit // MutableList<Int> is receiver , (paramters in parenthesis), return no value(Unit)
    //Lambda expressions with receiver are helpful 
    //when you want to create a domain-specific language (DSL).
    //Since you have access to the 
    //receiver object's member functions and properties 
    //without explicitly referencing the receiver,
    // your code becomes leaner.
 	// NOT NEEDED 
    
    
    
//     CLASSES AND INTERFACES
//     Any is a base class of all classes in kotlin & provide toStringfunction
    
//     class Car(val make:String, val model:String, val numberOfDoors: Int)
    
//     val car = Car("Toyota", "Corolla", 3)
//     println(car.toString())
//     println("Car1: make=${car.make}, model=${car.model}, numberOfDoors=${car.numberOfDoors}")

    
// //     ABSTRACT CLAssss->
// // Abstract classes can contain 
// // both functions and properties with implementation
// //  as well as
// //   functions and properties without implementation,
// //  known as abstract functions and properties.

// // 	abstract class Animal
// //     abstract fun makeSound() // abstract fun / method of class
// //     abstract val sound: String // abstract property of class
    
//     // abstract class product
    
//     abstract class Product(val name: String, var price: Double) {
//         abstract val category: String
//         fun productInfo(): String {
//             return "Product: $name, Category: $category, Price: $price"
//         }
//     }
    
//     class Electronic(name:String, price: Double, val warranty: Int): Product(name, price){
//         override val category = "Electronics"
//     }
    
// 	val lappi = Electronic("Laptop", 100000.0, 2)
//     println(lappi.productInfo())
    
// //     Although abstract classes are great for sharing code in this way, they are restricted 
// //     because classes in Kotlin only support single inheritance. 
//  //    If you need to inherit from multiple sources, consider using interfaces
    
    
    
//     INTERFACES


    // interface at bottom
//     class CreditCardPayment(val cardNumber: String, val name: String, val expiryDate: String) : PaymentMethod {
//         override fun initiatePayment(amount: Int) : String {
//             return "Payment of $$amount initiated using credit card"
//         }
//     }
    
//     val paymentMtd = CreditCardPayment("123123123123", "utkarsh", "12/25")
// 	println(paymentMtd.initiatePayment(1000))

// class CreditCardPayment(val cardNumber: String, val name: String, val expiryDate: String) : PaymentMethod, PaymentType {
//     override val paymentType : String = "CREDIT CARD"    
//     override fun initiatePayment(amount: Int) : String {
//             return "Payment of $$amount initiated using ${paymentType}"
//         }
//     }
    
//     val paymentMtd = CreditCardPayment("123123123123", "utkarsh", "12/25")
// 	println(paymentMtd.initiatePayment(1000))

	
// //     DELEGATIONsssssss
    
// // When you only want to override a small part of your parent's behavior,
// //  you need to repeat yourself a lot


//     open class Circle : Drawable {
//     override fun draw() {
//         TODO("An example implementation")
//     }

//     override fun resize() {
//         TODO("An example implementation")
//     }
//    override val color:String? = null
// }
// //     class RedCircle(val circle: Circle) : Circle {

// //     // Start of boilerplate code
// //     override fun draw() {
// //         circle.draw()
// //     }

// //     override fun resize() {
// //         circle.resize()
// //     }

// //     // End of boilerplate code
// //     override val color = "red"
// // }
//     class RedCircle(param: Circle) :Drawable by param { // keyword "by" used
//         override val color = "red"
//     }
    
//     val redcircle = RedCircle(Circle())
//     println(redcircle.color)
//     println(redcircle.resize()) // give error as not implemented
    
    
//     OBJECTS
    
// object declarations->
// use object declarations to declare a class with a single instance
// Objects in Kotlin are lazy, meaning they are created only when accessed
// !!!!!! named object cannot be local
// object DoAuth {
//     fun takeParams(username: String, password:String) {
//         println("input -> ${username} $password}")
//     }
// }	

//     DoAuth.takeParams("code and decode", "my unique password 123")

    
//     The DoAuth object is only created
//      when the function is called for the first time.
//		Object decaltion can also implemnt interface and override its props
    
    
//     DATA OBJECTSSSSSSSSSSSSSSSSSSSSS
// To make it easier to print the contents of an object declaration
// 	have toString() and equal() methods. Not copy() method like other classes have
    
    
// data object cannot be local
//     println(AppConfig)
//     println(AppConfig.appName)
    
    
    
//     COMPANION OBJECTSSSSSSSSSSSSS
//a class can have an object: a companion object
//only have one companion object per class.
// companion object is created only when its class is referenced for the first time.

// companion object Bonger {}
// Class bigben At end becz ->err : Modifier 'companion' is not applicable inside 'local class'.
    
//     BigBen.getBongs(12)
   
    
    
    
    
    
    // OPEN CLASSESSSSSSSSSSS
//     open class Vehicle(val make:String, val model:String)
    
    
    
//     class Car(make:String, model:String, val numberOfDoors: Int) : Vehicle (make, model)
    
    
//     val car = Car("Toyota", "corolla", 4)
//     println(car)
//     println("Car Info: Make - ${car.make}, Model - ${car.model}, Number of doors - ${car.numberOfDoors}")
    
//    // override inherited behavior
    
//     open class Vehicle(val make:String, val model:String) {
//         open fun displayInfo() {
//             println("Vehicle Info: Make - $make, Model - $model")
//         }
//     }
    
//     class Car(make:String, model:String, val numberOfDoors: Int) : Vehicle (make, model) {
//         override fun displayInfo() {
//             println("OverRidden")
//         }
//     }
    
    
//     val car = Car("Toyota", "corolla", 4)
//     println(car)
//     println(car.displayInfo())
    
    
// //     Best PRactice for Properties (class variables/properties)
// 	 open class Vehicle(val make: String, val model:String, val transmissionType: String = "Manual") {// BEST Practice for inthrited class
// //         open val transmissionType: String="Manual" BAD PRACICE
//     }
//     class Car(make:String, model:String, val numberOfDoors: Int): Vehicle(make, model,"Automatic") // removes unnecessary overrides
    
    
//     OPEN CLASS AND INTERFACE
// 	interfaces at bottom
//     parent class
// 	open class Vehicle(val make:String, val model:String)
//     open class Car(make:String, model:String, val numberOfDoors: Int): Vehicle(make, model)
    
//     class ElectricCar (
//     	   make:String,
//         model:String,
//         numberOfDoors:Int,
//         val capacity:Double,
//         val emission:String
//     ) : Car(make, model, numberOfDoors), EcoFriendly, ElectricVehicle {
//         override val emissionLevel: String = emission
//         override val batteryCapacity : Double = capacity
//     }
   
    
    
    
//     SPECIAL CLASSES......
    
    // 1. SEALED CLASSES -
    //  Sealed classes are a special type of abstract class.
    //  Once you declare that a class is sealed, 
    //  you can only create child classes from it within the same package
    // ***sealed class at bottom
//     sealed class Mammal (val name: String)
 	// Sealed classes are particularly useful when combined with a when expression
    // Local class cannot extend sealed class
//     class Cat(val catName: String): Mammal(catName)
//     class Human(val humanName: String, val job:String): Mammal(humanName)
    
//     fun greetMammal(mammal:Mammal) : String {
//         when(mammal) {
//             is Human -> return "hey you belly and brain"
//             is Cat -> return "hey you cute monster"
//         }
//     }
    
//     println(greetMammal(Cat("Snowy")))
    
    // 2. Enum classessssssssss
    
    // enums cannot be local
//     enum class State {
//         IDLE, RUNNING, FINISHED
//     }
//     val currentState = State.RUNNING 
    
//     val message = when(currentState) {
//         State.IDLE-> "Its idle"
//         State.RUNNING-> "Its running"
//         State.FINISHED-> "Its finished"
//     }
//     println(message)
    
    
    //Enum classes can have
    // properties and member functions just like normal classes.
    
//     Modifier 'enum' is not applicable to 'local class'. 
//     enum class Color (val rgb: Int) {
//         RED(0xFF0000),
//         GREEN(0x00FF00),
//         BLUE(0x0000FF),
//         YELLOW(0xFFFF00);	// ; to separate memeber fun from member property
        
//         fun containsRed() = (this.rgb and 0xFF0000 !=0)
        
//     }
    
//     val red = Color.RED
//     println(red.containsRed())
//     println(Color.BLUE.containsRed())
    
    
    // 3. INLINE VALUE CLASSES
    
    //want to create small objects from classes and use them only briefly.
    //special type of class that avoids this performance impact. However, they can only contain values.
//     An inline value class must have a single property initialized in the class header.

// have not to be local class
//     @JvmInline
//     value class Email (val address: String)
//     fun sendEmail(email: Email) {
//         println("Sending email to ${email.address}")
//     }
    
//     val myEmail = Email("heyhey@hey.com")
//     sendEmail(myEmail)
    //We can use it directly in your code without creating an object.
    // This can significantly reduce memory footprint 
    
    
  
    
//   PROPERTIES.............  
    
    
// //     1. BACKING FIELD 
// //     Backing fields are also useful when you want to add logging,
// //      send notifications when a property value changes, 
// //     or use additional logic that compares the old and new property values.
//     class Person {
//     var name: String = ""
//         set(value) {
//             //we can not use memeber name here- give stackoverflow error
//             field = value.replaceFirstChar { firstChar -> firstChar.uppercase() }
//         }
// }

//     val person = Person()
//     person.name = "kodee"
//     println(person.name)
//     // Kodee
    
    
    
    
//     2. EXTENSION PROPERTIES
//     Extension properties allow you to add new properties to existing classes without modifying their source code.
//     However, extension properties in Kotlin do not have backing fields.
//     This means that you need to write the get() and set() functions yourself.
    
    
    // local data class  and extension properties is prohibited
//     data class Person(val firstName: String, val lastName: String)

    // Extension property to get the full name
//     val Person.fullName: String
//         get() = "$firstName $lastName"
	
//     val person = Person(firstName = "John", lastName = "Doe")
// 	println(person.fullName)
    
    
    
    
    
    
//     NULL SAFETYYYYYYYYYYYYYYYYYYYYYYYYYYYYY
    
    /*
     * 	is checks if the object has the type and returns a boolean value.
	 *	!is checks if the object doesn't have the type and returns a boolean value.
     */
    
    
//     fun printObjectType(obj: Any) {
//         when (obj) {
//                 is Int -> println("It's an Integer with value $obj")
//                 !is Double -> println("It's NOT a Double")
//                 else -> println("Unknown type")
//             }
// 	}
//     val myInt =43
//     val myDouble = 3.23
//     val myList = listOf(1,23,3)
//     printObjectType(myInt)
//     printObjectType(myDouble)
//     printObjectType(myList)
    
    
//     as and as? operators
/*
 *To explicitly cast an object to any other type use the as operator.
 This includes casting from a nullable type to its non-nullable counterpart. 
 If the cast isn't possible, the program crashes at runtime.
 This is why it's called the unsafe cast operator.
 */
    
//  	val a: String? = null
//     val b = a as String
//     println("------------${b}------------")
//     println("------------${b}------------") 
//     runtimeError- null cannot be cast to non-null type kotlin.String
 
// 	val a: String? = null
// 	val b = a as? String
//     println("------------${b}------------")
    
//     fun calculateTotalStringLength(items: List<Any>): Int {
//         return items.sumOf {(it as? String)?.length :0)}
//     }
    
    
    
    
//     NULLABLE VALUES AND COLLECTIONS....
    
    
//     val emails: List<String?> = listOf("alice@example.com", null, "bob@example.com", null, "carol@example.com")
// 	val validEmails = emails.filterNotNull()
// 	println(validEmails)

    
//     val serverConfig = mapOf(
//         "appConfig.json" to "App Configuration",
//         "dbConfig.json" to "Database Configuration"
//     )

//     val requestedFile = "appConfig.json"
//     val configFiles = listOfNotNull(serverConfig[requestedFile])

//     println(configFiles)
    
    
    
    
//     // Temperatures list
//     val temperatures = listOf(15, 18, 21, 21, 19, 17, 16)

//     //   highest temperature 
//     val maxTemperature = temperatures.maxOrNull()
//     println("Highest temperature recorded: ${maxTemperature ?: "No data"}")

//     //   lowest temperature 
//     val minTemperature = temperatures.minOrNull()// return lowest or if empty null
//     println("Lowest temperature recorded: ${minTemperature ?: "No data"}")
    
    
    
    
    
    
    
//     val temperatures = listOf(15, 18, 21, 21, 19, 17, 16)
//     val singleHotDay1 = temperatures.singleOrNull{ it == 30 } // checks unique(one time repeated) else null
//     println("Single hot day with 30 degrees: ${singleHotDay1 ?: "None"}")
//     val singleHotDay2 = temperatures.singleOrNull{ it == 21 } // checks unique(one time repeated) else null
//     println("Single hot day with 30 degrees: ${singleHotDay2 ?: "None"}")
//     val singleHotDay3= temperatures.singleOrNull{ it == 18 } // checks unique(one time repeated) else null    
//     println("Single hot day with 30 degrees: ${singleHotDay3 ?: "None"}")
    
    
//     data class User(val name: String?, val age: Int?)

//     val users = listOf(
//         User(null, 25),
//         User("Alice", null),
//         User("Bob", 30)
//     )
	
//     val firstNonNullName = users.firstNotNullOfOrNull { it.name }
// 	println(firstNonNullName)
    
    
//    	val itemPrices = listOf(20, 35, 15, 40, 10)
//     val totalPrice = itemPrices.reduceOrNull {runningTotal, price -> runningTotal+price}
//     println("Total price of items in the cart: ${totalPrice ?: "No items"}")

//     val emptyCart = listOf<Int>()
// 	val emptyTotalPrice = emptyCart.reduceOrNull { runningTotal, price -> runningTotal + price }
// 	println("Total price of items in the empty cart: ${emptyTotalPrice ?: "No items"}")
    
    
    
// //     Early returns and the Elvis operator - more returns but easy to read
// 	fun getNumberOfFriends(users: Map<Int, User>, userId: Int): Int {
//     	val user = users[userId] ?: return -1
// 	    return user.friends.size
// 	}
// // more concise - this approach needs multiple safe calls
// //  because the users[userId] might return a null value,
// //   making the code slightly harder to read
//     fun getNumberOfFriends(users: Map<Int, User>, userId: Int): Int {
//     	return users[userId]?.friends?.size ?: -1
// 	}
    
    
    
 // return@lit -> will return to explicit label
    fun foo1() {
        listOf(1, 2, 3, 4, 5).forEach lit@{
            if (it == 3) return@lit // local return to the caller of the lambda - the forEach loop
            print(it)
        }
        println(" done with explicit label")
    }
//      implicit return label
    fun foo2() {
        listOf(1, 2, 3, 4, 5).forEach {
            if (it == 3) return@forEach // local return to the caller of the lambda - the forEach loop
            print(it)
        }
        println(" done with implicit label")
    }

    // simulating break 
    fun foo3() {
        run loop@{
            listOf(1, 2, 3, 4, 5).forEach {
                if (it == 3) return@loop // non-local return from the lambda passed to run
                print(it)
            }
        }
    	println(" done with nested loop")
	}
    foo1()
    foo2()
    foo3()
    
    
    
    
//     return@a 1 //-> return 1 at label @a

// -------------------------------------------------------------------------------------------    

// The standard library -  
// readily available in any Kotlin file without the need to import it explicitly:


// Some parts of the standard library require an import 
// before you can use them in your code.
// import kotlin.time.* 
// -> * is a wildcard import that tells Kotlin to import everything
// OR explicit imports
//import kotlin.time.Duration
// import kotlin.time.Duration.Companion.hours

// 	Kotlin library complememts standard library
// 	import kotlinx.datetime.*

//     val now = Clock.System.now() // Get current instant
//     println("Current instant: $now")

//     val zone = TimeZone.of("America/New_York")
//     val localDateTime = now.toLocalDateTime(zone)
//     println("Local date-time in NY: $localDateTime")


// Opt in to APIs
// for experimental or in development features or class
	@OptIn(ExperimentalUnsignedTypes::class)
    // Create an unsigned integer array
    val unsignedArray: UIntArray = uintArrayOf(1u, 2u, 3u, 4u, 5u)

    // Modify an element
    unsignedArray[2] = 42u
    println("Updated array: ${unsignedArray.joinToString()}")
    // Updated array: 1, 2, 42, 4, 5


    
    
}	


    data class Person(val firstName: String, val lastName: String)	
    val Person.fullName: String
        get() = "$firstName $lastName"
	
	
	@JvmInline
    value class Email (val address: String)
    fun sendEmail(email: Email) {
        println("Sending email to ${email.address}")
    }


	enum class State {
        IDLE, RUNNING, FINISHED
    }

    enum class Color (val rgb: Int) {
        RED(0xFF0000),
        GREEN(0x00FF00),
        BLUE(0x0000FF),
        YELLOW(0xFFFF00);	// ; to separate memeber fun from member property
        
        fun containsRed() = (this.rgb and 0xFF0000 !=0)
        
    }

    sealed class Mammal (val name: String)
	class Cat(val catName: String): Mammal(catName)
    class Human(val humanName: String, val job:String): Mammal(humanName)

	interface EcoFriendly {
        val emissionLevel : String
    }
    interface ElectricVehicle {
        val batteryCapacity: Double
    }
	
    
	class BigBen{
        companion object Bonger {
            fun getBongs(nTimes: Int){
                repeat(nTimes){println("BONGSSS ${it}")}
            }
        }
    }
    
	object DoAuth {
        fun takeParams(username: String, password:String) {
            println("input -> ${username} ${password}")
        }
    }	
    
    
    data object AppConfig {
        var appName: String = "My E-Commerce website"
        var version: String = "1.2.0"
    }
    
	interface Drawable {
        fun draw()
        fun resize()
        val color : String?
    }
	interface PaymentMethod {
        fun initiatePayment(amount:Int): String
    }
    interface PaymentType {
        val paymentType : String
    }