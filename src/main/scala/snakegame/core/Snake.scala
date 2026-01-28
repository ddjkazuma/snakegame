package snakegame.core

import scala.collection.mutable.ListBuffer
import snakegame.model.*

class Snake private (positions: collection.mutable.ListBuffer[Position], direction: Option[Direction] = None){
  // how do I know the changes will make if i really move
  val changes: Changes = new Changes
  def move(dir: Direction): Unit = {
    val currentHeadPos = positions.head
    val nextHeadPos = currentHeadPos.next(dir)

    if positions.contains(nextHeadPos) then throw IllegalArgumentException(s"wrong direction: ${dir.productPrefix}")
    Position(column = nextHeadPos.column, row = nextHeadPos.row) +=: positions
  }

  def getPositions: List[Position] = {
    positions.toList
  }

  def nextTarget(dir: Direction):Position = {
    val currentHeadPos = positions.head
    val targetPosition = currentHeadPos.next(dir)
    if positions.contains(targetPosition) then throw IllegalArgumentException(s"can't move to ${targetPosition.column}, ${targetPosition.row} because it's already part of the snake")
    targetPosition
  }

  def moveTo(targetPosition: Position, eating: Boolean): Unit = {
    targetPosition +=: positions
    if !eating then positions.remove(positions.length -1)
  }

}

object Snake {
  def apply(left: Int, top: Int):Snake = {
    val positions = ListBuffer(Position(left, top))
    new Snake(positions)
  }

  def apply(position: Position): Snake = {
    val positions = ListBuffer(position)
    new Snake(positions)
  }

}
