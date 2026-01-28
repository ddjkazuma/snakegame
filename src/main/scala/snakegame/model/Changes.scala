package snakegame.model

import scala.collection.mutable

private type PositionChange = (Array[Position], Array[Position])



class Changes(var nextChange: Option[PositionChange] = None) {
  private val size = 5
  private val changeStack: mutable.ArrayDeque[PositionChange] = mutable.ArrayDeque.empty[PositionChange]

  def willChange(change: PositionChange): Unit = {
    nextChange = Some(change)
  }

  def doChange():Unit = {
    nextChange.match {
      case None => throw new RuntimeException("can't change because no change stack is preserved")
      case Some(change) =>
        changeStack.prepend(change)
        if changeStack.length > size then changeStack.removeLast()
    }
  }

  def next():Option[PositionChange] = {
    changeStack.headOption
  }

  def current():Option[PositionChange] = {
    if changeStack.length >= 2 then Some(changeStack(1))
    else None
  }

}