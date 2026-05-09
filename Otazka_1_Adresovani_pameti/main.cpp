#include <iostream>
using namespace std;

class Person {

public:
    string name;
    int age;

    Person(string n, int a) {
        name = n;
        age = a;
    }
};

int main() {
    //Vytvarime pointer na int a ukazujeme na hodnotu 10
    int x = 10;
    int* p = &x;
    //Zmena hodnoty pomocí pointeru
    *p = 20;

    cout << x << endl;
    //Uvolnění paměti
    int* p = nullptr;
    //Vytvarime pointer na int a alokujeme paměť pro jednu hodnotu
    int* p = new int(5);
    //Vytvarime pointer na objekt Person a alokujeme paměť pro tento objekt
    Person* p = new Person("Alice", 25);

    cout << p->name << endl;
    cout << p->age << endl;

    //Uvolnění paměti
    delete p;
    return 0;
}