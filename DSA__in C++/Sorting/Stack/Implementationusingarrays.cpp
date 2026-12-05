
#include <bits/stdc++.h>
using namespace std;

class stImpl {
    int top = -1;
    int st[10];

public:
    void push(int x) {
        if (top >= 9) {
            cout << "Stack Overflow\n";
            return;
        }

        top = top + 1;
        st[top] = x;
    }

    int Top() {
        if (top == -1) {
            cout << "Stack is Empty\n";
            return -1;
        }

        return st[top];
    }

    void pop() {
        if (top == -1) {
            cout << "Stack is Empty\n";
            return;
        }

        top = top - 1;
    }

    int size() {
        return top + 1;
    }
};

int main() {
    stImpl s;

    s.push(10);
    s.push(20);
    s.push(30);

    cout << s.Top() << endl;
    cout << s.size() << endl;

    s.pop();

    cout << s.Top() << endl;
    cout << s.size() << endl;

    return 0;
}