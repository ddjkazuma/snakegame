package snakegame.model

enum GamingState:
  case Running
  case Paused
  case Finished

enum UIControlState:
  case Menu
  case Quit

enum GameState:
  case Gaming(gamingState: GamingState)
  case UIControl(uIControlState: UIControlState)