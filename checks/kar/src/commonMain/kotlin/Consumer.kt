import pl.mareklangiewicz.abcdk.AB
import pl.mareklangiewicz.tuplek.tre
import pl.mareklangiewicz.ulog.ULogLevel
import pl.mareklangiewicz.upue.Puee

fun consume(level: ULogLevel): AB<Triple<String, Int, Char>, Nothing> {
  val encode = Puee<ULogLevel, Triple<String, Int, Char>> { (it.name to it.ordinal) tre it.symbol }
  return AB.A(encode(level))
}
