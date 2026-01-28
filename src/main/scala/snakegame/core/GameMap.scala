package snakegame.core

import scala.util.Random

import snakegame.model.*

class GameMap(val points: Array[Point], private var foodPos: Position) {

  // fixme this is not a good design
  def flushFoodPos(snake: Snake):Unit = {
    // recover the food point landscape to Ground
    points.find(point => point.position == foodPos).get.landscape = Landscape.Ground
    val availablePoints =  points.filter(point =>
      point.landscape == Landscape.Ground && !snake.getPositions.contains(point.position)
    )
    // get new foodPosition
    val foodPointIndex = Random.between(0, availablePoints.length)
    foodPos = points(foodPointIndex).position

  }
  def synFoodLandscape():Unit = {
    points.find(point => point.position == foodPos).get.landscape = Landscape.FOOD
  }


}