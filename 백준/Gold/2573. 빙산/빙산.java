import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    static int[] dr = {0,1,0,-1};
    static int[] dc = {1,0,-1,0};
    static int[][] maps;
    static int N;
    static int M;
    static List<int[]> list;
    static boolean[][] visited;
    //1년씩 지날때마다 체크? 사방이 0인 지점이 있으면 ++;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        maps = new int[N][M];
        int count=0;
        list = new ArrayList<>();
        
        for(int i = 0 ; i < N ; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < M ; j ++){
                maps[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        boolean flag = true;

        //4방향 체크 후 주변에 0이 있으면 --;
        while(flag){
            if(checkDivide()){
                flag = false;
                break;
            }
            int checkNum = 0;
            for(int i=0; i<N; i++){
                for(int j=0; j<M; j++){
                    if(maps[i][j] != 0){
                        checkNum++;
                       melting(i,j);
                    }
                }
            }
            for(int[] temp : list){
                    if(maps[temp[0]][temp[1]]>=1){
                        maps[temp[0]][temp[1]]--;
                    }
                 }
                list = new ArrayList<>();
            count++;
            if(checkNum == 0){
                break;
            }
        }
        System.out.println(flag == true ? 0 : count);
    }


    
    static void melting(int r, int c){
        for(int i = 0 ; i<4; i++){
            int nr = r + dr[i];
            int nc = c + dc[i];
            if(nr <0 || nc <0|| nr>=N || nc>=M)
                continue;
            if(maps[nr][nc] ==0)
            list.add(new int[]{r,c});
            
        }
    }

    static boolean checkDivide(){
        visited = new boolean[N][M];
        int checkCount=0;
        for(int i = 0 ; i< N;i++){
            for(int j=0;j<M;j++){
                if(!visited[i][j] && maps[i][j] != 0){
                    bfs(i,j);
                    checkCount++;
                }
            }
        }
        if(checkCount >= 2){
            return true;
        }
        return false;
    }
    static void bfs(int r, int c){
        Queue<int[]> Q = new ArrayDeque<>();
        Q.offer(new int[] {r,c});
        visited[r][c] = true;
        while(!Q.isEmpty()){
            int[] temp = Q.poll();
            for(int i = 0 ; i < 4; i ++){
                int nr = temp[0] + dr[i];
                int nc = temp[1] + dc[i];
                if(nr <0 || nc <0 || nr>= N || nc>= M)
                    continue;
                if(visited[nr][nc] || maps[nr][nc] == 0)
                    continue;
                Q.offer(new int[]{nr,nc});
                visited[nr][nc] = true;
            }
        }
    }



    
}