public class Block{
    private int bors;
    private boolean status;
    private int x;
    private int y;
    
    public Block(int x, int y){
        this.x=x;
        this.y=y;
        bors=0;
        status=false;
   }
   
   public Block(int x, int y,int bors, boolean status){
        this.x=x;
        this.y=y;
        this.bors=0;
        this.status=status;
   }
   
    public boolean getStatus(){
        return status;
    }
    
    //updates the status of a block based on the number of neighbors
    public void setStatusBors(){
        getBors();
        if (bors==3){
            status=true;
        }else if (bors == 1 || bors == 0 || bors>=4){
            status=false;
        }
    }
   
    public void setStatus(boolean status){
       this.status=status;
    }
   //gets the number of neighbors surrounding a block
    public void getBors(){
        bors=0;
        if (y == 0){
            if (x ==0){
                if (GameBoard.oldGameBoard[y][x+1].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y+1][x+1].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y+1][x].getStatus()){
                    bors++;
                }
            }else if (x == 19){
                if (GameBoard.oldGameBoard[y][x-1].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y+1][x-1].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y+1][x].getStatus()){
                    bors++;
            }
           }else{
                if (GameBoard.oldGameBoard[y][x-1].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y+1][x-1].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y+1][x].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y+1][x+1].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y][x+1].getStatus()){
                    bors++;
              }
           }
       }else if (y==19){
           if (x ==0){
                if (GameBoard.oldGameBoard[y-1][x].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y-1][x+1].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y][x+1].getStatus()){
                    bors++;
                }
           }else if (x == 19){
                if (GameBoard.oldGameBoard[y][x-1].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y-1][x-1].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y-1][x].getStatus()){
                    bors++;
                }
           }else{
                if (GameBoard.oldGameBoard[y][x-1].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y-1][x-1].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y-1][x].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y-1][x+1].getStatus()){
                    bors++;
                } if (GameBoard.oldGameBoard[y][x+1].getStatus()){
                    bors++;
              }
           }
       }else if (x==0){
            if (GameBoard.oldGameBoard[y-1][x].getStatus()){
                bors++;
            } if (GameBoard.oldGameBoard[y-1][x+1].getStatus()){
                bors++;
            } if (GameBoard.oldGameBoard[y][x+1].getStatus()){
                bors++;
            } if (GameBoard.oldGameBoard[y+1][x+1].getStatus()){
                bors++;
            } if (GameBoard.oldGameBoard[y+1][x].getStatus()){
                bors++;
            }
       }else if(x==19){
           if (GameBoard.oldGameBoard[y-1][x].getStatus()){
                bors++;
            } if (GameBoard.oldGameBoard[y-1][x-1].getStatus()){
                bors++;
            } if (GameBoard.oldGameBoard[y][x-1].getStatus()){
                bors++;
            } if (GameBoard.oldGameBoard[y+1][x-1].getStatus()){
                bors++;
            } if (GameBoard.oldGameBoard[y+1][x].getStatus()){
                bors++;
            }
        }else{
            if (GameBoard.oldGameBoard[y-1][x-1].getStatus()){
                bors++;
            } if (GameBoard.oldGameBoard[y-1][x].getStatus()){
                bors++;
            } if (GameBoard.oldGameBoard[y-1][x+1].getStatus()){
                bors++;
            } if (GameBoard.oldGameBoard[y][x+1].getStatus()){
                bors++;
            } if (GameBoard.oldGameBoard[y+1][x+1].getStatus()){
                bors++;
            } if (GameBoard.oldGameBoard[y+1][x].getStatus()){
                bors++;
            } if (GameBoard.oldGameBoard[y+1][x-1].getStatus()){
                bors++;
            } if (GameBoard.oldGameBoard[y][x-1].getStatus()){
                bors++;
            }
        }
    }
    public int getX(){
        return x;
    }
    public int getY(){
        return y;
    }
    public int getNumBors(){
        return bors;
    }
}