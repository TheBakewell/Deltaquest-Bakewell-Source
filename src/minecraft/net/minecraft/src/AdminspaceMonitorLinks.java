package net.minecraft.src;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import net.minecraft.client.Minecraft;

public class AdminspaceMonitorLinks {
	public static Map<String, int[]> links = new HashMap<String, int[]>();
	
    public static int[] selectedMonitor = null;

    static boolean loaded = false;

    private static String key(int x, int y, int z) {
        return x + "," + y + "," + z;
    }

    private static File getFile(World world) {
        return new File(
            Minecraft.getMinecraftDir(),
            "saves/" + world.levelName + "/adminspace_links.dat"
        );
    }

    public static void load(World world) {
        if (loaded) return;
        loaded = true;

        links.clear();

        try {
            File file = getFile(world);
            if (!file.exists()) return;

            DataInputStream in =
                new DataInputStream(new FileInputStream(file));

            NBTTagCompound root =
                CompressedStreamTools.readCompressed(in);

            in.close();

            NBTTagList list = root.getTagList("Links");

            for (int i = 0; i < list.tagCount(); i++) {
                NBTTagCompound tag =
                    (NBTTagCompound) list.tagAt(i);

                int x1 = tag.getInteger("x1");
                int y1 = tag.getInteger("y1");
                int z1 = tag.getInteger("z1");
                int x2 = tag.getInteger("x2");
                int y2 = tag.getInteger("y2");
                int z2 = tag.getInteger("z2");

                links.put(key(x1,y1,z1), new int[]{x2,y2,z2});
                links.put(key(x2,y2,z2), new int[]{x1,y1,z1});
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void save(World world) {
        try {
            NBTTagList list = new NBTTagList();
            HashSet<String> saved = new HashSet<String>();

            for (Map.Entry<String, int[]> e : links.entrySet()) {
                String k = e.getKey();
                int[] d = e.getValue();

                String reverse = key(d[0], d[1], d[2]);

                if (saved.contains(k) || saved.contains(reverse))
                    continue;

                saved.add(k);
                saved.add(reverse);

                String[] p = k.split(",");

                NBTTagCompound tag = new NBTTagCompound();
                tag.setInteger("x1", Integer.parseInt(p[0]));
                tag.setInteger("y1", Integer.parseInt(p[1]));
                tag.setInteger("z1", Integer.parseInt(p[2]));
                tag.setInteger("x2", d[0]);
                tag.setInteger("y2", d[1]);
                tag.setInteger("z2", d[2]);

                list.setTag(tag);
            }

            NBTTagCompound root = new NBTTagCompound();
            root.setTag("Links", list);

            DataOutputStream out =
                new DataOutputStream(new FileOutputStream(getFile(world)));

            CompressedStreamTools.writeCompressed(root, out);
            out.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void link(World world, int x1,int y1,int z1, int x2,int y2,int z2) {
        links.put(key(x1,y1,z1), new int[]{x2,y2,z2});
        links.put(key(x2,y2,z2), new int[]{x1,y1,z1});
        save(world);
    }

    public static void unlink(World world, int x, int y, int z) {
        int[] other = links.remove(key(x,y,z));
        if (other != null) {
            links.remove(key(other[0], other[1], other[2]));
        }
        save(world);
    }

    public static int[] getLinked(int x, int y, int z) {
        return links.get(key(x,y,z));
    }
}
