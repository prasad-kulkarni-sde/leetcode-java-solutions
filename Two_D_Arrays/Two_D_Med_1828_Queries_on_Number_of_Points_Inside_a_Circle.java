package Two_D_Arrays;
class Solution1828 {
    public boolean is_it(int a,int b,int c,int d,int e){
        if((c-a)*(c-a) + (d-b)*(d-b) <= e*e) return true;
        return false;

    }
    public int[] countPoints(int[][] points, int[][] queries) {
        int[]answer= new int[queries.length];
        int index=0;
        for(int i=0;i<queries.length;i++){
            int count=0;
            for(int j=0;j<points.length;j++){
                if(is_it(queries[i][0],queries[i][1],points[j][0],points[j][1],queries[i][2]))
                    count++;
            }
            answer[index++]=count;
        }

        return answer;
    }
}
public class Two_D_Med_1828_Queries_on_Number_of_Points_Inside_a_Circle {
    public static void main(String[] args) {
        int[][]points = {{1,1},{2,2},{3,3},{4,4},{5,5}};
        int[][]queries = {{1,2,2},{2,2,2},{4,3,2},{4,3,3}};
        int[]ans= new Solution1828().countPoints(points,queries);
        for (int i : ans) {
            System.out.print(i+" ");

        }

    }
}
