package com.rohit.prep.DSA.problems.arrays;

import java.util.HashSet;

public class ValidSudoku {

    public boolean isValidSudoku(char[][] board) {

        for(int i=0;i<board.length;i++){
            HashSet<Character> rowSet = new HashSet<>();
            HashSet<Character> colSet = new HashSet<>();
            for(int j=0;j<board.length;j++){
                if(board[i][j]!='.'){
                    if(!rowSet.add(board[i][j])){
                        return false;
                    }
                }
                if(board[j][i]!='.'){
                    if(!colSet.add(board[j][i])){
                        return false;
                    }
                }
            }
        }
        for(int i=0;i<9;i=i+3){
            for(int j=0;j<9;j=j+3){
                HashSet<Character> matrix = new HashSet<>();
                for(int k=i;k<i+3;k++){
                    for(int l=j;l<j+3;l++){
                        if(board[k][l]!='.'){
                            if(!matrix.add(board[k][l])){
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

}
