package javaProject;

class user_array {
    user arr[] = new user[100];
    int sz = 0;

    void add_user(user u) {
        if (sz < arr.length)
            arr[sz++] = u;
    }

    user find_user(String acc) {
        for (int i = 0; i < sz; i++)
            if (arr[i].acc_no.equals(acc))
                return arr[i];
        return null;
    }

    void del_user(String acc) {
        for (int i = 0; i < sz; i++) {
            if (arr[i].acc_no.equals(acc)) {
                for (int j = i; j < sz - 1; j++)
                    arr[j] = arr[j + 1];
                sz--;
                return;
            }
        }
    }
}