package snakegame.model

enum Input:
  case DirectionInput(direction: Direction)
  case UIInput(UIControl: UIControl)

enum Direction:
  case Up, Down, Left, Right

enum UIControl:
  case Quit
  
