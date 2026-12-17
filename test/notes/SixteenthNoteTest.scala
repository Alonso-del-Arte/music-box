package notes

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

class SixteenthNoteTest {

  @Test def testUnicodeSymbol(): Unit = {
    println("symbolUnicode")
    val note = new SixteenthNote
    val expected = ('\uD834', '\uDD61')
    val actual = note.symbolUnicode
    val message = s"Surrogates for ${expected._1}${expected._2}"
    assertEquals(expected, actual, message)
  }

}
