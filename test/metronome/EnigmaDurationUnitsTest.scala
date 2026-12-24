package metronome

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

import scala.util.Random

object EnigmaDurationUnitsTest {

  def passThrough(obj: Any): Any = obj

}

class EnigmaDurationUnitsTest {

  @Test def testToStringOneEDU(): Unit = {
    val instance = new EnigmaDurationUnits(1)
    val expected = "1 EDU"
    val actual = instance.toString
    assertEquals(expected, actual)
  }

  @Test def testToString(): Unit = {
    println("toString")
    val count = 2 + Random.nextInt(4095)
    val instance = new EnigmaDurationUnits(count)
    val expected = s"$count EDUs"
    val actual = instance.toString
    assertEquals(expected, actual)
  }

  @Test def testReferentialEquality(): Unit = {
    val count = Random.nextInt(4096) + 1
    val instance = new EnigmaDurationUnits(count)
    val message = s"${instance.toString} should be equal to itself"
    assert(instance.equals(instance), message)
  }

  @Test def testNotEqualsNull(): Unit = {
    val count = Random.nextInt(4096) + 1
    val instance = new EnigmaDurationUnits(count)
    val message = s"${instance.toString} should not equal null"
    assert(!instance.equals(null), message)
  }

  @Test def testNotEqualsDiffClass(): Unit = {
    val count = Random.nextInt(4096) + 1
    val instance = new EnigmaDurationUnits(count)
    val obj = EnigmaDurationUnitsTest.passThrough(this)
    val message = s"${instance.toString} should not equal ${obj.toString}"
    assert(!instance.equals(obj), message)
  }

  @Test def testNotEqualsDiffEDUCount(): Unit = {
    val countA = Random.nextInt(4096) + 1
    val countB = countA + Random.nextInt(4096) + 1
    val someEDUs = new EnigmaDurationUnits(countA)
    val diffEDUs = new EnigmaDurationUnits(countB)
    val message = s"${someEDUs.toString} should not equal ${diffEDUs.toString}"
    assert(!someEDUs.equals(diffEDUs), message)
  }

  @Test def testEquals(): Unit = {
    println("equals")
    val count = Random.nextInt(4096) + 1
    val someEDUs = new EnigmaDurationUnits(count)
    val sameEDUs = new EnigmaDurationUnits(count)
    assertEquals(someEDUs, sameEDUs)
  }

  @Test def testHashCode(): Unit = {
    println("hashCode")
    val step = 64
    val start = 2048 + step * Random.nextInt(step)
    val end = start + 4096
    val instances = (start to end by step).map(new EnigmaDurationUnits(_))
    val hashes = instances.map(_.hashCode()).toSet
    val expected = instances.size
    val actual = hashes.size
    val message = s"There should be $expected hashes for as many instances"
    assertEquals(expected, actual, message)
  }

  @Test def testCompare(): Unit = {
    println("compare")
    val step = 64
    val start = 2048 + step * Random.nextInt(step)
    val end = start + 4096
    val expected = (start to end by step).map(new EnigmaDurationUnits(_)).toList
    val list = Random.shuffle(expected)
    val actual = list.sorted
    assertEquals(expected, actual)
  }

  @Test def testApply(): Unit = {
    println("apply")
    val count = Random.nextInt(4096) + 1
    val expected = new EnigmaDurationUnits(count)
    val actual = EnigmaDurationUnits(count)
    assertEquals(expected, actual)
  }

  @Test def testConstructorRejectsNegativeCount(): Unit = {
    val badCount = -Random.nextInt(4096) - 1
    val message = s"Constructor should've rejected count $badCount"
    val t = assertThrows(classOf[IllegalArgumentException], () => {
      val badInstance = new EnigmaDurationUnits(badCount)
      println(s"$message, not given ${badInstance.toString}")
    }, message)
    val excMsg = t.getMessage
    assert(excMsg != null, "Exception message should not be null")
    assert(!excMsg.isBlank, "Exception message should not be blank")
    val numStr = badCount.toString
    val containsMsg = s"Exception message should contain $numStr"
    assert(excMsg.contains(numStr), containsMsg)
    println(excMsg)
  }

}
