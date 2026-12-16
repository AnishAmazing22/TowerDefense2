
package com.example.towerdefense2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import java.util.ArrayList;

public class Runner extends Application {

    private final int cols = 10, rows = 6, pathLength = 21;
    private ArrayList<int[]> path = new ArrayList<>();


    @Override
    public void start(Stage stage) {
        Pane pane = new Pane();
        path = genPath(pathLength);


        Shop shop = new Shop();
        //shop.renderShop(pane);

        pane.widthProperty().addListener((o, a, b) -> draw(pane));
        pane.heightProperty().addListener((o, a, b) -> draw(pane));

        stage.setScene(new Scene(pane, 800, 600));
        stage.setTitle("Tower Defense");
        stage.show();
        draw(pane);
    }

    private void draw(Pane pane) {
        pane.getChildren().clear();

        double s = Math.min(pane.getWidth()/cols, pane.getHeight()/rows);
        double x = (pane.getWidth()-cols*s)/2;
        double y = (pane.getHeight()-rows*s)/2;


        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Rectangle sq = new Rectangle(x+c*s, y+r*s, s, s);

                if (onPath(r, c)) sq.setFill(Color.rgb(239, 205, 145));
                else sq.setFill(Color.rgb(105, 155, 90));


                sq.setStroke(Color.TRANSPARENT);


                pane.getChildren().add(sq);
            }
        }
    }



    private boolean onPath(int r, int c) {
        for (int[] p : path)
            if (p[0] == r && p[1] == c) return true;
        return false;


    }

    private ArrayList<int[]> genPath(int n) {
        if (n < 15 || n > rows*cols || n%2 == 0) throw new IllegalArgumentException("Invalid path length");

        ArrayList<int[]> p = new ArrayList<>();
        boolean[][] used = new boolean[rows][cols];

        p.add(new int[]{0, 0});
        used[0][0] = true;


        if (!search(0, 0, n, p, used, new int[]{500000}))
            throw new RuntimeException("Could not generate path");

        return p;
    }

    private boolean search(int r, int c, int n, ArrayList<int[]> p, boolean[][] used, int[] budget) {
        if (--budget[0] < 0) return false;
        if (r == rows-1 && c == cols-1) return p.size() == n;



        if (p.size() >= n) return false;

        int[][] dirs = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        ArrayList<int[]> next = new ArrayList<>();
        for (int[] d :dirs) {
            int nr = r+d[0], nc = c+d[1];

            if (nr < 0 || nr >= rows || nc < 0 || nc >= cols || used[nr][nc])
                continue;

            int count = 0;



            for (int[] q : p)
                if (Math.abs(nr-q[0])+Math.abs(nc-q[1]) == 1)
                    count++;

            int left = n-p.size()-1;
            int dist = rows-1-nr+cols-1-nc;


            if (count == 1 && dist <= left && (left-dist)%2 == 0)
                next.add(new int[]{nr, nc});
        }

        for (int i = next.size()-1; i > 0; i--) {
            int j = (int)(Math.random()*(i+1));
            int[] temp = next.get(i);
            next.set(i, next.get(j));

            next.set(j, temp);

        }



        for (int[] q : next) {
            used[q[0]][q[1]] = true;
            p.add(q);
            if (search(q[0], q[1], n, p, used, budget))
                return true;
            p.remove(p.size()-1);


            used[q[0]][q[1]] = false;
        }


        return false;
    }

    public static void main(String[] args) {
        launch(args);
    }
}