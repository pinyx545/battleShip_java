public class Board {
    // decalring the 2D array 
    char[][]ocean;
    int shipLength;
    public Board(){
        ocean=new char[10][10];
        setupBoard();
}
//filing the empty parts with ~
public void setupBoard(){
    for(int row=0; row<10;row++){
       for( int col=0;col<10;col++){
           ocean[row][col]='~';
       }
    }
}
//this is themthod to print out the grid to the console so we can see it 
public void  printBoard(){
    for( int row=0;row<10;row++){
        for(int col=0;col<10;col++){
            if (ocean[row][col]=='S'){
                System.out.print("~ ");
            }
            else{
            System.out.print(ocean[row][col]+" ");
            }
        }
        //after fisnishing a row ,move to the next line 
        System.out.println();
    }

}
public void placeShip(){ 
    //picking the random length between the 2 or 5 
    shipLength=(int)(Math.random()*4)+2;
    // picking the orientation = 0 for the horizantal , 1 for the vertical
    int orientation=(int)(Math.random()*2);
    if(orientation == 0){
        // horizntelplacement 
        int row = (int)(Math.random()* 10); //getting random row from 0-9
        int startCol= (int)(Math.random() * (10 - shipLength + 1)); // not to go beyond the bandary

        for (int i =0;i<shipLength;i++){
            ocean[row][startCol + i]='S';
        }
    }
    else{
        //vertical placement
        int col=(int)(Math.random()* 10); // any column from 0-9
        int startRow=(int)(Math.random() * (10 - shipLength + 1));
        
        for ( int i = 0 ; i < shipLength ; i++){
            ocean[startRow + i][col]='S';
        }
    }

}
public int getShipLength(){
    return shipLength;
}
public boolean checkShot(int row , int col){
    if(ocean[row][col]=='S'){
        ocean[row][col]='X';
        System.out.println("BOOM, That's a HIT!");
        return true;

    }
    else{
        ocean[row][col]='O';
        System.out.println("Splash...That's a MISS!");
        return false;
    }
}
}
