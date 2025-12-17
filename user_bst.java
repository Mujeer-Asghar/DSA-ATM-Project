package javaProject;

public class user_bst {
    bst_node root;

    public class bst_node {
        user usr;
        bst_node left, right;

        bst_node(user usr) {
            this.usr = usr;
        }
    }

    void add_bst(user u) {
        root = add_rec(root, u);
    }

    bst_node add_rec(bst_node node, user u) {
        if (node == null)
            return new bst_node(u);
        if (u.acc_no.compareTo(node.usr.acc_no) < 0)
            node.left = add_rec(node.left, u);
        else
            node.right = add_rec(node.right, u);
        return node;
    }

    user find_bst(String acc) {
        return find_rec(root, acc);
    }

    user find_rec(bst_node node, String acc) {
        if (node == null)
            return null;
        if (acc.equals(node.usr.acc_no))
            return node.usr;
        if (acc.compareTo(node.usr.acc_no) < 0)
            return find_rec(node.left, acc);
        return find_rec(node.right, acc);
    }

    void del_bst(String acc) {
        root = del_rec(root, acc);
    }

    bst_node del_rec(bst_node node, String acc) {
        if (node == null)
            return null;
        if (acc.compareTo(node.usr.acc_no) < 0)
            node.left = del_rec(node.left, acc);
        else if (acc.compareTo(node.usr.acc_no) > 0)
            node.right = del_rec(node.right, acc);
        else {
            if (node.left == null)
                return node.right;
            if (node.right == null)
                return node.left;
            bst_node min = get_min(node.right);
            node.usr = min.usr;
            node.right = del_rec(node.right, min.usr.acc_no);
        }
        return node;
    }

    bst_node get_min(bst_node n) {
        while (n.left != null)
            n = n.left;
        return n;
    }
}