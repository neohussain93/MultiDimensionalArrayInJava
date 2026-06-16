class multiDimenssional{
    public static void main(String[] args){

        // Score of Students

        int [][][] sccores = {
            {{20,58},{19,59},{20,60}},
            {{18,56},{17,59}},
            {{15,60},{14,55},{19,54}}
        };

        // three students
        // each students has some exmas
        // each exam has two terms like 20 ans 60 percents

        for(int i=0; i<sccores.length; i++){
            for(int j=0; j<sccores[i].length; j++){
                for(int k=0; k<sccores[j].length; k++){
                    System.out.print("  "+ sccores[i][j][k]);
                }
                System.out.println();
            }

        }
    }
}