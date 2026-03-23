//> using scala 3.6.4

@main def helloName(): Unit =
  // prompt the user
  print("Enter your name: ")
  // read a line from stdin
  val name = scala.io.StdIn.readLine()
  // greet the user
  println(s"Hello, $name!")