fun main() {
//     println("Hello world!!!")
    
// 	val a = 5
// 	println(a)
//     var b = a
//     b=a*55
// 	println(b)
	
//     val a: Int = 100
//     println(a)
    
//     val b : Int
//     b =200
//     println(b)
    
//     var c: String = "hey hi"
// 	println(c)
    
//     var x: UByte
//    Error as x not initialized 
//     println(x)
    
//     val x: Long = 1_000_000
//     println(x)
//     val y : Boolean = false // true
//     println(y)
    
//     val z : Char = '\n'
//     println(z)
    
    
// //     list , set , maps
//     val readOnlyShapes :List<String> = listOf("circle","triangle")
//     println(readOnlyShapes)
    
//     val shapes : MutableList<String> = mutableListOf("circle", "triangle", "square")
//     println(shapes)
    
//     // casting
//     val shapesForReadOnlyUsingCasting : List<String> = shapes
//     println(shapesForReadOnlyUsingCasting)
    
//     //for accessing elements
//     println(shapes[1])
    
//     // for first and last element
//     println("First -> ${shapes.first()} \nLast -> ${shapes.last()}")
//     // for count of elements
//     println(shapes.count())
//     // is element present
//     println("xyz" in shapes)
// 	// add and remove
//     shapes.add("hexagon")
//     println(shapes)
//     shapes.remove("triangle")
//     println(shapes)

// //     SETS
//     val readOnlySet= setOf("apple", "banana")
//     val mutableSet :MutableSet<String> = mutableSetOf("yapple", "benana")
//     println(readOnlySet)
//     println(mutableSet) 
//     val readOnlySet2 :Set<String> = setOf("apple", "banana")
//     val readOnlySet3 :Set<String> = mutableSet
// 	println(readOnlySet)
// 	println(readOnlySet2)
    
//     println(readOnlySet.count())
//     println("apple" in readOnlySet)
// //     error
// //     println(readOnlySet.add("cherry"))
// //     println(readOnlySet.remove("cherry"))


//     println(mutableSet.add("cherry"))
//     println(mutableSet.remove("cherry"))
    
//     // MAP
//     val readOnlyMap = mapOf("apple" to 100, "kiwi" to 200)
//     println(readOnlyMap)
    
//     val mutableMap: MutableMap<String,Int> = mutableMapOf("a" to 1000, "b" to 2000)
//     println(mutableMap)
    
    
//     println(mutableMap["apple"])
//     println(mutableMap["a"])
    
    
//     mutableMap["a"] = 123
//     println(mutableMap)
    
// 	mutableMap.remove("a")
//     println(mutableMap)

// 	println(mutableMap.keys)
//     println(mutableMap.values)


    
    // control flow... conditional exp and loops
    
    
// // 	if else
//     val check :Boolean = false
//     if(check) {
//         println("TRUE")
//     } else {
//         println("FALSE")
//     }
    
    
// 	println(if(check) !!check else !check)
    
//     when with a subject
//     val obj = "hello"
//     when(obj) {
//         "1"-> println("one")
//         "hello"->println("hello")
//         else -> println("UNKNOWN")
//     }
    
// //     when without subject

// var trafficLight = "ETC"
// val x = when{
//     trafficLight == "GREEN"-> "GO"
//     trafficLight == "RED"-> "STOP"
//     else -> "Malfunction"
// }
// println(x)

    
// //      RANGES
//     var ranges: IntRange = 1..4 
//     println(ranges)
// 	   ranges = 1..<4
//     println(ranges)
//     ranges = 12..4
//     println(ranges)
//     var ranges2 = 5 downTo -11 step 2
//     println(ranges2)
//     var ranges3 :CharRange = 'a'..'z'
//     println(ranges3)
//     var ranges4 = 'z' downTo 'a' step 5
//     println(ranges4)
    
//     // Loops 
//     // FOR LOOP
//     for(number in 1..5){
//         println(number)
//     }
//     val cakes = listOf("carrot", " cheese", "chocolate")
//     for (cake in cakes) println(cake)
    
// //     WHITE LOOP
// 	var count =10
// 	while(count !=0) {
//         count--;
//         println("--- $count ---")
//     }
    
// //     DO WHILE LOOP
// 	var count2 = 10
// 	do {
//         println("*** $count2 ****")
//     count2--} while(count2!=0)	
    
// //     FUNCTIONS
//     fun hello(){
//         println("hello")
//     }
    
//     hello()

//     fun sum (x:Int, y:Int=9999): Int{
//         println(x+y)
//         return x+y
//     }
//     sum(2,3)
//     // names argument
//     sum(x=3, y=5)
//     // using default parameters
//     sum(1)
    
//     // explicitly declaring "Unit" as type. it has one value ie Unit
//     fun nonReturningFunction():Unit{
//         println("I am not returning any thing")
//     }
//     nonReturningFunction()
	
//     // Single exp function
//     fun diff(x: Int, y: Int) = x-y
//     println("----- ${diff(333,-9999)} ---------")

// 	// LAMBDA EXP
    
    // val upperCaseString = {text : String -> text.uppercase()}
//     println(upperCaseString("input in lower case, output in uppercase"))

// 	// LAMBDA Exp  without parameters
//     val noParameterFun = {println("noParameterFun")}
//     noParameterFun()
    
    
//     // Pass lambda exp to other fun
//     val nums = listOf(1,2,3, -9,-1)
//     val positives = nums.filter({x-> x>0})
//     println("++++ ${positives} ++++")
    
//     val isNegative = {x: Int -> x<0}
//     val negatives = nums.filter(isNegative)
//     println("---- ${negatives} -----")
    
//     val positives2 = nums.filter{x-> x>0}
//     println("++++ ${positives2} ++++")

// 	println("trippling nums elements using .map  ${nums.map{x:Int -> x*3}}")


// // Function types
//     val upperCaseStringLambdaExp : (String) -> String = {text -> text.uppercase()}
//     println(upperCaseStringLambdaExp("Hell NO"))

// // 	Return from function
// 	fun toSec(time:String) : (Int)-> Int = when(time) {
//         "hrs"-> {value -> value * 60 *60}
//         "mins" -> {value -> value *60}
//         else -> {  value -> value}
//     }
// 	val hrToSec = toSec("hrs")
//     println("From 24 hrs To seconds ${hrToSec(24)}")

// // Invoke separately
// println(toSec("hrs")(24))
// println({text : String-> text.uppercase()}("hell000000"))

// // Trailing Lambda exp-> can removed from parameter and attached to last
// println(listOf(1,2,3).fold(0, {x, item -> x+item}))
// println(listOf(1,2,3).fold(0) {x, item -> x+item})



// // run {println(" RUNNNNNNN")} it takes only lambda 
// // so () is dropped  from run({println("runnnnn")})

    
// //     	CLASSES and OBJECTS
// //     	
//     class Customer (val id: Int , val email:String){
//         val category :String = "fool"
//         fun printId(){
//             println("ID -> ${id}")
//             println("ID -> ${this.id}")
//         }
        
//     }
    
// //     // content in between parenthesis (...) called as Class header 
//     class Client(val id: Int,val  email: String = "DefaultEmail") {}
	
//     val client1 = Client(1,"ut@uk.com")
// 	println(client1.toString())
// 	val customer1 = Customer(0,"customer@gmail.com")
//     // Accessing the properties of class
//     println(" Client1 id - ${client1.id} and email - ${client1.email}")
// 	println(" Customer1 id - ${customer1.id} and email - ${customer1.email} and cat - ${customer1.category}")
	
//     customer1.printId()


//     // DATA CLASS -> Classes for storing data and comes with additional functions 
// 	// like compare print copy etc
// 	data class User(val name:String, var id:Int)
// 	val user1 = User("Alex", 1)
//     println(user1)
    
//     val user2 = User("Ben", 2)
//     println(user2)
//     println(user1 == user2)
    
//     val user3 = user1.copy(id = 99)
//     println(user3)
    
    
//     NULLABLE TYPES
    var neverNull : String = "It will never be null"
//     neverNull = null // Error -Null cannot be a value of a non-null type 'String'
    
    var nullable: String? = "It will be assigned to null"
    nullable =null
    println(nullable)
    
    var neverNullStr = "It will never be null"
//     neverNullStr = null // By default, null values aren't accepted

    fun strLength(notNull : String): Int {
        return notNull.length
    }
    println(strLength(neverNull)) // print 21
//     println(strLength(nullable))// Error - Argument type mismatch
    
    val str: String? = "hey" 
    println(str == null)
    println(str != null)
    
    // Safe calls
    
    fun lenStr (maybeString: String?) : Int? = maybeString?.length
    
    println("len of null -> ${lenStr(null)}")
    println("len of maybeString -> ${lenStr("Hi HI")}")
    
    
    // Elvis Operator
    println("notNullString"?.length ?: 0)
    println(""?.length?:"empty") // return 0 i.e length as it is not null
     val nullString: String? = null
    println(nullString?.length?:"null string") // return null string as nullstring is null
    println(nullString?.length ?: 0) // return 0 as nullstring is null   
}