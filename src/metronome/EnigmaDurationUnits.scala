package metronome

class EnigmaDurationUnits(val count: Int) {
  if (count < 0) {
    val excMsg = s"Count $count is not valid"
    throw new IllegalArgumentException(excMsg)
  }

}
