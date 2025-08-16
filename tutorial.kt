// Kotlin Tutorial: beginner -> advanced
// Run this file with kotlinc and kotlin, or include in a Gradle project.
// This file is organized into sections. Read comments for guidance.

import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
// Note: kotlinx.coroutines import removed so this file can compile without external dependencies.
// If you add kotlinx.coroutines to the classpath (see README_COROUTINES.md), you can use the
// original coroutine-based example. For now we provide a small threaded fallback.

// -----------------------------
// Contract / small checklist (inputs/outputs) used in examples
// - Most example functions print to stdout to demonstrate behavior.
// - Data shapes: simple primitives, data classes, collections.
// - Error modes: examples show exceptions and safe handling.
// -----------------------------

// -----------------------------
// Definitions: compact glossary of terms learners should know
// Placed near the top so terms are defined before they are used below.
// -----------------------------
fun definitionsExample() {
	println("-- Definitions (glossary) --")
	val defs = linkedMapOf(
		"Kotlin" to "A modern JVM language from JetBrains; concise, safe, and interoperable with Java.",
		"JVM" to "Java Virtual Machine - runtime that executes bytecode on many platforms.",
		"JDK / JRE" to "JDK = Java Development Kit (compiler/tools); JRE = Java Runtime Environment (runtime).",
		"kotlinc" to "Kotlin compiler — compiles .kt files to JVM bytecode or other targets.",
		"Standard Library" to "Kotlin's stdlib: collection utilities, I/O helpers, common types and extensions.",
		"Null-safety" to "Kotlin's type system distinguishes nullable (T?) and non-null (T) to reduce NPEs.",
		"Elvis operator (?:)" to "Provides a default value when an expression is null (a ?: b).",
		"Smart cast" to "Compiler automatically casts a variable after a successful type check.",
		"Lambda" to "Anonymous function expression used as a value, e.g. { x -> x * 2 }.",
		"Higher-order function" to "A function that takes or returns other functions.",
		"Extension function" to "Add new functions to existing types without inheriting or copying.",
		"Data class" to "Concise class for holding data; auto-generates equals, hashCode, toString, and copy().",
		"Sealed class" to "Restricted class hierarchy - useful for finite ADTs like Result or events.",
		"Coroutine" to "Lightweight concurrency primitive (kotlinx.coroutines) for structured async code.",
		"Companion object" to "A singleton-like object inside a class for factory methods and static-like members.",
		"object (declaration)" to "Defines a singleton instance (good for single global state or utilities).",
		"Reified" to "Allows access to actual type arguments at runtime for inline generic functions.",
		"DSL" to "Domain Specific Language; Kotlin supports concise DSLs via lambdas with receiver."
	)

	for ((k, v) in defs) println("$k: $v")
	println()
}

// -----------------------------
// Beginner: basics, types, control flow, functions
// -----------------------------

fun basics() {
	println("-- Basics --")

	// Variables and types
	var mutable: Int = 10
	val immutable = "Hello Kotlin"
	println("mutable=$mutable, immutable=$immutable")

	// Type inference and nullable types
	val inferred = 3.14 // Double
	val maybe: String? = null
	println("inferred=$inferred, maybe length=${maybe?.length ?: "null"}")

	// Control flow
	val x = 5
	if (x in 1..10) println("x is between 1 and 10")

	for (i in 0 until 3) print(i)
	println()

	// When expression
	val result = when (x) {
		0 -> "zero"
		in 1..5 -> "small"
		else -> "large"
	}
	println("when result: $result")
}

// -----------------------------
// Intermediate: deeper Kotlin features
// These examples assume the learner knows basic syntax and control flow.
// Focus: null-safety internals, extension functions, generics, and useful
// standard idioms.
// -----------------------------

fun nullSafetyExample() {
	println("-- Null safety (intermediate) --")
	// Elvis operator and safe-call
	val maybe: String? = null
	val length = maybe?.length ?: -1 // elvis provides default
	println("maybe length=$length")

	// Not-null assertion (use sparingly; throws NPE)
	try {
		val n: String? = null
		println(n!!.length)
	} catch (e: Exception) {
		println("Caught expected exception from !! -> ${e::class.simpleName}")
	}
}


inline fun <reified T> Any.isType() = this is T
fun extensionsAndGenericsExample() {
	println("-- Extensions & Generics (intermediate) --")

	// Extension function
	fun String.isEmail(): Boolean = this.contains("@")
	println("hello@example.com isEmail=${"hello@example.com".isEmail()}")

	// Generic class: a simple stack
	class Stack<T> {
        private val data = mutableListOf<T>()
		fun push(item: T) = data.add(item)
		fun pop(): T? = if (data.isEmpty()) null else data.removeAt(data.lastIndex)
	}
	val s = Stack<Int>()
	s.push(10); s.push(20)
	println("stack pop=${s.pop()}")

	// Inline + reified example for type checks at runtime (advanced-kinda but useful)
	println("123 is Int? = ${123.isType<Int>()}")
}

// -----------------------------
// Advanced: metaprogramming, concurrency patterns, DSLs, coroutines (notes)
// These examples introduce more advanced features and are suitable once
// the learner is comfortable with earlier sections.
// -----------------------------


	typealias UserId = Int

fun advancedExamples() {
	println("-- Advanced topics --")

	// Inline classes / value classes (JVM: JVM inline classes require Kotlin 1.5+)
	// For demo we'll use a typealias as lightweight example.
	val id: UserId = 42
	println("UserId example: $id")

	// Simple DSL-like builder usage (Kotlin's lambdas with receiver)
	class Html { val children = mutableListOf<String>(); fun render() = children.joinToString("") }
	fun html(block: Html.() -> Unit): Html { val h = Html(); h.block(); return h }
	val page = html { children += "<p>Hello</p>"; children += "<p>World</p>" }
	println("DSL render: ${page.render()}")

	// Reflection basics (class reference only; full reflection needs kotlin-reflect)
	println("Reflection: class name of Person -> ${Person::class.simpleName}")

	// Concurrency: structured suggestions
	println("Advanced concurrency notes: prefer coroutines (kotlinx.coroutines) for cooperative async, use Executors for interop with Java threads.")

	// Coroutine example is provided in the file commented out; to run it add
	// the kotlinx.coroutines dependency. For learning, read the commented
	// block and then enable when ready.
}

// -----------------------------
// Functions: higher-order, lambdas, default and named args
// -----------------------------

fun higherOrderExamples() {
	println("-- Functions & Lambdas --")

	fun operate(a: Int, b: Int, op: (Int, Int) -> Int): Int = op(a, b)
	val sum = operate(2, 3) { u, v -> u + v }
	println("sum=$sum")

	// Default and named parameters
	fun greet(name: String = "Guest", punctuation: String = "!") =
		println("Hello, $name$punctuation")
	greet()
	greet(punctuation = "?", name = "Sam")
}

// -----------------------------
// Collections & functional ops
// -----------------------------

fun collectionsExample() {
	println("-- Collections --")
	val nums = listOf(1, 2, 3, 4, 5)
	val evens = nums.filter { it % 2 == 0 }.map { it * it }
	println("evens squared: $evens")

	// Mutable collections
	val m = mutableListOf("a", "b")
	m += "c"
	println(m)
}

// -----------------------------
// Data classes, destructuring, and immutability
// -----------------------------

data class Person(val name: String, val age: Int)

fun dataClassExample() {
	println("-- Data classes --")
	val p = Person("Alice", 30)
	val (name, age) = p
	println("name=$name, age=$age")
}

// -----------------------------
// OOP: classes, interfaces, inheritance, visibility
// -----------------------------

open class Animal(val name: String) {
	open fun speak() = println("$name makes a sound")
}

class Dog(name: String) : Animal(name) {
	override fun speak() = println("$name: Woof!")
}

interface Drivable {
	fun drive()
}

class Car(val model: String) : Drivable {
	override fun drive() = println("Driving $model")
}

fun oopExample() {
	println("-- OOP --")
	val dog = Dog("Rex")
	dog.speak()
	val car: Drivable = Car("Kotlin-1")
	car.drive()
}

// -----------------------------
// Error handling and idiomatic Kotlin: sealed classes for results
// -----------------------------

sealed class Result<out T> {
	data class Ok<T>(val value: T) : Result<T>()
	data class Err(val reason: String) : Result<Nothing>()
}

fun safeDivide(a: Int, b: Int): Result<Int> =
	if (b == 0) Result.Err("Division by zero") else Result.Ok(a / b)

fun errorHandlingExample() {
	println("-- Error handling --")
	when (val r = safeDivide(10, 0)) {
		is Result.Ok -> println("result=${r.value}")
		is Result.Err -> println("error=${r.reason}")
	}
}

// -----------------------------
// Concurrency & Async (no external deps): Thread & Executor examples
// -----------------------------

fun threadAsyncExample() {
	println("-- Thread async example --")
	val executor = Executors.newFixedThreadPool(3)
	for (i in 1..5) {
		executor.submit {
			Thread.sleep((200L * i))
			println("Task $i done on ${Thread.currentThread().name}")
		}
	}
	executor.shutdown()
	executor.awaitTermination(2, TimeUnit.SECONDS)
}

// -----------------------------
// Coroutines example (requires kotlinx.coroutines). Provided here commented
// and explained in README. If you add the dependency, uncomment to run.
// Dependency (Gradle): implementation "org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3"
// -----------------------------


// Uncomment after adding kotlinx.coroutines to classpath

fun coroutinesExample() {
	println("-- Coroutines example (fallback - no kotlinx available) --")
	// Simulate lightweight tasks using threads so this example compiles without kotlinx.
	val workers = List(3) { i ->
		Thread {
			println("Simulated coroutine working $i on ${Thread.currentThread().name}")
			try { Thread.sleep(200) } catch (_: InterruptedException) {}
		}
	}
	workers.forEach { it.start() }
	workers.forEach { it.join() }
}


// -----------------------------
// Best practices (small bullets implemented):
// - Prefer immutability (val)
// - Use small functions and pure functions where possible
// - Use data classes for simple state carriers
// - Use sealed classes for closed hierarchies (results, events)
// - Fail fast for programmer errors, handle recoverable errors explicitly
// -----------------------------

// -----------------------------
// Design Patterns (categorized)
// This section groups popular patterns into Creational, Structural, and
// Behavioral categories. Each example includes a short comment describing
// intent and a minimal Kotlin implementation or idiomatic equivalent.
// -----------------------------

// -----------------------------
// Creational Patterns
// Purpose: control object creation. Use when instantiation must be flexible
// or vary by context.
// -----------------------------

// Singleton: one global instance. Kotlin `object` is the idiomatic way.
object AppConfig {
	// configuration example
	val name = "KotlinTutorial"
}

// Factory: encapsulate creation logic and return an interface/abstract type.
interface Product { fun info(): String }
class ConcreteProductA: Product { override fun info() = "Product A" }
class ConcreteProductB: Product { override fun info() = "Product B" }

object ProductFactory {
	// Simple factory: choose concrete type at runtime based on input
	fun create(type: String): Product = when (type) {
		"A" -> ConcreteProductA()
		"B" -> ConcreteProductB()
		else -> throw IllegalArgumentException("Unknown type")
	}
}

// Builder: helpful for constructing complex objects step-by-step.
class House(val doors:Int, val windows:Int, val hasGarage:Boolean)
class HouseBuilder {
	var doors=1
	var windows=2
	var hasGarage=false
	fun doors(n:Int)=apply{doors=n}
	fun windows(n:Int)=apply{windows=n}
	fun garage(b:Boolean)=apply{hasGarage=b}
	fun build()=House(doors,windows,hasGarage)
}

// Prototype: create new objects by copying/cloning an existing instance.
// Kotlin data classes provide copy() which is often sufficient.
data class Config(var url:String)

// -----------------------------
// Structural Patterns
// Purpose: compose classes/objects into larger structures while keeping
// interfaces simple.
// -----------------------------

// Adapter: make an existing class conform to a new interface.
class OldPrinter { fun printOld(msg: String) = println("OLD: $msg") }
interface NewPrinter { fun print(msg: String) }
class PrinterAdapter(val old: OldPrinter): NewPrinter { override fun print(msg: String) = old.printOld(msg) }

// Decorator: add behavior to an object dynamically without changing its
// interface. In Kotlin, wrap the interface and forward calls.
interface Notifier { fun send(msg: String) }
class BasicNotifier: Notifier { override fun send(msg: String) = println("Send: $msg") }
class EmailNotifier(val inner: Notifier): Notifier {
	override fun send(msg: String) {
		// pre-processing
		println("[email header]")
		inner.send(msg)
	}
}

// Facade: provide a simplified high-level interface over a set of classes.
class AuthService { fun login(u:String,p:String)= u=="u" && p=="p" }
class DBService { fun save(o:Any) = println("saved $o") }
class AppFacade(val auth: AuthService, val db: DBService) {
	// High-level method hides multiple subsystem calls.
	fun saveIfAuthorized(u:String,p:String,o:Any){
		if (auth.login(u,p)) db.save(o) else println("unauthorized")
	}
}

// -----------------------------
// Behavioral Patterns
// Purpose: algorithms and assignment of responsibilities between objects.
// -----------------------------

// Strategy: encapsulate interchangeable algorithms behind a common
// interface. Example: pluggable sort strategies.
interface SortStrategy { fun sort(list: MutableList<Int>) }
class BubbleSort: SortStrategy {
	override fun sort(list: MutableList<Int>) {
		// naive in-place bubble
		for (i in 0 until list.size) for (j in 0 until list.size-1-i) if (list[j] > list[j+1]) { val t=list[j]; list[j]=list[j+1]; list[j+1]=t }
	}
}
class KotlinSort: SortStrategy { override fun sort(list: MutableList<Int>) = list.sort() }
class SortContext(var strategy: SortStrategy) { fun sort(list: MutableList<Int>) = strategy.sort(list) }

// Observer: publish-subscribe where observers register for updates.
class Subject {
	private val observers = mutableListOf<(String) -> Unit>()
	fun addObserver(o: (String) -> Unit) = observers.add(o)
	fun notifyAll(msg: String) = observers.forEach { it(msg) }
}

// Command: wrap requests as objects, useful for queues/undo.
interface Command { fun execute() }
class PrintCommand(val msg:String): Command { override fun execute() = println(msg) }

// State: object changes behavior when its internal state changes.
interface State { fun handle(): String }
class OnState: State { override fun handle() = "ON" }
class OffState: State { override fun handle() = "OFF" }
class Switch(var state: State) {
	fun flip() { state = if (state is OnState) OffState() else OnState() }
	fun status() = state.handle()
}

// Template Method: define skeleton of algorithm in base class and defer
// steps to subclasses.
abstract class Worker {
	fun work() { setup(); doWork(); cleanup() }
	protected open fun setup(){}
	protected abstract fun doWork()
	protected open fun cleanup(){}
}
class ConcreteWorker: Worker() { override fun doWork() = println("Working") }

// Convenience example runner for patterns, shows how patterns map to real
// usage and what they solve (small demos).
fun designPatternsExample() {
	println("-- Design Patterns (categorized) --")

	// Creational
	println("Singleton: ${AppConfig.name}")
	val pA = ProductFactory.create("A"); println("Factory-> ${pA.info()}")
	val house = HouseBuilder().doors(3).windows(5).garage(true).build(); println("Builder-> house doors=${house.doors}")
	val cfg = Config("http://"); val cfg2 = cfg.copy(url = "https://"); println("Prototype(copy)-> cfg=${cfg.url}, cfg2=${cfg2.url}")

	// Structural
	val adapter = PrinterAdapter(OldPrinter()); adapter.print("hi via adapter")
	val notif: Notifier = EmailNotifier(BasicNotifier()); notif.send("hello decorated")
	val facade = AppFacade(AuthService(), DBService()); facade.saveIfAuthorized("u","p","myobj")

	// Behavioral
	val ctx = SortContext(KotlinSort()); val list = mutableListOf(5,3,1,4); ctx.sort(list); println("Strategy-> sorted=$list")
	val subj = Subject(); subj.addObserver { println("Observer-> $it") }; subj.notifyAll("an event")
	val cmd = PrintCommand("Run Command"); cmd.execute()
	val sw = Switch(OnState()); println("State before=${sw.status()}"); sw.flip(); println("State after=${sw.status()}")
	val worker = ConcreteWorker(); worker.work()
}

// -----------------------------
// Sequential programming example (pure, step-by-step processing)
// -----------------------------

fun sequentialExample() {
	println("-- Sequential programming --")
	val data = listOf(1,2,3,4,5)
	val processed = data.map { it * 2 }.filter { it % 4 == 0 }.fold(0) { acc, v -> acc + v }
	println("processed result: $processed")
}

// -----------------------------
// Small test harness / runner that calls each section.
// -----------------------------

fun main() {
	println("Kotlin tutorial runner starting...")
	// Print glossary of key terms for learners
	definitionsExample()
	// Beginner
	basics()
	higherOrderExamples()
	collectionsExample()

	// Intermediate
	dataClassExample()
	oopExample()
	nullSafetyExample()
	extensionsAndGenericsExample()
	errorHandlingExample()

	// Concurrency (simple Java interop example)
	threadAsyncExample()

	// Advanced
	// To run the coroutine examples, add kotlinx.coroutines to classpath and uncomment the block near the top.
	// coroutinesExample()
	designPatternsExample()
	advancedExamples()
	sequentialExample()
	println("Done. See README.md for coroutine setup and more notes.")
}
