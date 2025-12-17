package javaProject;

public class user_list {
    ll_node head;

    public class ll_node {
        user usr;
        ll_node next;

        ll_node(user usr) {
            this.usr = usr;
        }
    }

    void add_usr(user u) {
        ll_node n = new ll_node(u);
        if (head == null)
            head = n;
        else {
            ll_node t = head;
            while (t.next != null)
                t = t.next;
            t.next = n;
        }
    }

    user find_usr(String acc) {
        ll_node t = head;
        while (t != null) {
            if (t.usr.acc_no.equals(acc))
                return t.usr;
            t = t.next;
        }
        return null;
    }

    void del_usr(String acc) {
        if (head == null)
            return;
        if (head.usr.acc_no.equals(acc)) {
            head = head.next;
            return;
        }
        ll_node t = head;
        while (t.next != null) {
            if (t.next.usr.acc_no.equals(acc)) {
                t.next = t.next.next;
                return;
            }
            t = t.next;
        }
    }
}