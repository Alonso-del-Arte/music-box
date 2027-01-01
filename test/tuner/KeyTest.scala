package tuner

object KeyTest {

  val SHARP_MAJOR_KEY_NAMES = Array("G major", "D major", "A major", "E major",
    "B major", "F-sharp major", "C-sharp major")

  val FLAT_MAJOR_KEY_NAMES = Array("F major", "B-flat major", "E-flat major",
    "A-flat major", "D-flat major", "G-flat major", "C-flat major")

}

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

class KeyTest {

  @Test def testFlatMajorKeysNameASCII(): Unit = {
    for (flats <- 1 to 7) {
      val key = new Key((-flats).toByte)
      val expected = KeyTest.FLAT_MAJOR_KEY_NAMES(flats - 1)
      val actual = key.nameASCII
      val message = s"Name in ASCII for major key with $flats flat(s)"
      assertEquals(expected, actual, message)
    }
  }

  @Test def testFlatMajorKeysExplicitlyMajorNameASCII(): Unit = {
    for (flats <- 1 to 7) {
      val key = new Key((-flats).toByte, true)
      val expected = KeyTest.FLAT_MAJOR_KEY_NAMES(flats - 1)
      val actual = key.nameASCII
      val message = s"Name in ASCII for major key with $flats flat(s)"
      assertEquals(expected, actual, message)
    }
  }

  @Test def testFlatMinorKeysNameASCII(): Unit = {
    val minorKeyNames = Array("D minor", "G minor", "C minor", "F minor",
      "B-flat minor", "E-flat minor", "A-flat minor")
    for (flats <- 1 to 7) {
      val key = new Key((-flats).toByte, false)
      val expected = minorKeyNames(flats - 1)
      val actual = key.nameASCII
      val message = s"Name in ASCII for minor key with $flats flat(s)"
      assertEquals(expected, actual, message)
    }
  }

  @Test def testCMajorNameASCII(): Unit = {
    val key = new Key(0)
    val expected = "C major"
    val actual = key.nameASCII
    val message = "Name in ASCII for major key with no sharps or flats"
    assertEquals(expected, actual, message)
  }

  @Test def testCMajorExplicitlyMajorNameASCII(): Unit = {
    val key = new Key(0, true)
    val expected = "C major"
    val actual = key.nameASCII
    val message = "Name in ASCII for major key with no sharps or flats"
    assertEquals(expected, actual, message)
  }

  @Test def testAMinorNameASCII(): Unit = {
    val key = new Key(0, false)
    val expected = "A minor"
    val actual = key.nameASCII
    val message = "Name in ASCII for minor key with no sharps or flats"
    assertEquals(expected, actual, message)
  }

  @Test def testSharpMajorKeysNameASCII(): Unit = {
    for (sharps <- 1 to 7) {
      val key = new Key(sharps.toByte)
      val expected = KeyTest.SHARP_MAJOR_KEY_NAMES(sharps - 1)
      val actual = key.nameASCII
      val message = s"Name in ASCII for major key with $sharps sharp(s)"
      assertEquals(expected, actual, message)
    }
  }

  @Test def testSharpMajorKeysExplicitlyMajorNameASCII(): Unit = {
    for (sharps <- 1 to 7) {
      val key = new Key(sharps.toByte, true)
      val expected = KeyTest.SHARP_MAJOR_KEY_NAMES(sharps - 1)
      val actual = key.nameASCII
      val message = s"Name in ASCII for major key with $sharps sharp(s)"
      assertEquals(expected, actual, message)
    }
  }

  @Test def testSharpMinorKeysNameASCII(): Unit = {
    val minorKeyNames = Array("E minor", "B minor", "F-sharp minor",
      "C-sharp minor", "G-sharp minor", "D-sharp minor", "A-sharp minor")
    for (sharps <- 1 to 7) {
      val key = new Key(sharps.toByte, false)
      val expected = minorKeyNames(sharps - 1)
      val actual = key.nameASCII
      val message = s"Name in ASCII for minor key with $sharps sharp(s)"
      assertEquals(expected, actual, message)
    }
  }

}
