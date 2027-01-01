package tuner

import java.util.Locale

class Key(val sharps: Byte, val isMajor: Boolean = true) {

  // TODO: Write tests for this
  def name(locale: Locale): String = "NOT IMPLEMENTED YET"

  // TODO: Refactor to use root locale resource bundle
  def nameASCII: String = if (this.isMajor) {
    this.sharps match {
      case -7 => "C-flat major"
      case -6 => "G-flat major"
      case -5 => "D-flat major"
      case -4 => "A-flat major"
      case -3 => "E-flat major"
      case -2 => "B-flat major"
      case -1 => "F major"
      case 0 => "C major"
      case 1 => "G major"
      case 2 => "D major"
      case 3 => "A major"
      case 4 => "E major"
      case 5 => "B major"
      case 6 => "F-sharp major"
      case 7 => "C-sharp major"
      case _ => "??? ????"
    }
  } else {
    this.sharps match {
      case -7 => "A-flat minor"
      case -6 => "E-flat minor"
      case -5 => "B-flat minor"
      case -4 => "F minor"
      case -3 => "C minor"
      case -2 => "G minor"
      case -1 => "D minor"
      case 0 => "A minor"
      case 1 => "E minor"
      case 2 => "B minor"
      case 3 => "F-sharp minor"
      case 4 => "C-sharp minor"
      case 5 => "G-sharp minor"
      case 6 => "D-sharp minor"
      case 7 => "A-sharp minor"
      case _ => "???? ???"
    }
  }

}
