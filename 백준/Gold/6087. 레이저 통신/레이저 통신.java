import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    static int W;
    static int H;
    static char[][] maps;
    static int[][] dis;
    static List<int[]> C;
    static boolean[][] visited;
    static int[] dr = {0,1,0,-1};
    static int[] dc = {1,0,-1,0};
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        W = Integer.parseInt(st.nextToken());
        H = Integer.parseInt(st.nextToken());
        maps = new char[H][W];
        dis = new int[H][W];
        C = new ArrayList<>();
        visited = new boolean[H][W];
        for(int i = 0; i < H ; i++){
            String line = br.readLine();
            for(int j = 0 ; j < W ; j++){
                maps[i][j] = line.charAt(j);
                if(maps[i][j] == 'C'){
                    C.add(new int[]{i,j});
                }
            }
        }

        Queue<int[]> Q = new ArrayDeque<>();
        int[] start = C.get(0);
        Q.offer(new int[]{start[0],start[1],0});
        visited[start[0]][start[1]] = true;
        while(!Q.isEmpty()){
            int[] temp = Q.poll();
            int r = temp[0];
            int c = temp[1];
            int count = temp[2];
            for(int i = 0; i<4; i++){
                int nr = r + dr[i];
                int nc = c + dc[i];
                while(nr >= 0 && nc >= 0 && nr < H && nc < W && maps[nr][nc] != '*'){
                    if(visited[nr][nc] && dis[nr][nc] < count){
                        break;
                    }
                    
                    if(!visited[nr][nc]){
                        if(maps[nr][nc] == 'C'){
                            System.out.println(count);
                            return;
                        }
                        dis[nr][nc] = count;
                        visited[nr][nc] = true;
                        Q.offer(new int[]{nr,nc,count+1});
                    }
                    nr += dr[i];
                    nc += dc[i];
                }
            }
        }    
    }
}