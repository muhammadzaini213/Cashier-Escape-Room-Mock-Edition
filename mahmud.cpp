#include <chrono>
#include <iostream>
#include <limits>
#include <random>
#include <string>

int readChoice() {
    int choice;
    while (!(std::cin >> choice)) {
        std::cin.clear();
        std::cin.ignore(std::numeric_limits<std::streamsize>::max(), '\n');
        std::cout << "Please enter a number: ";
    }
    return choice;
}

long long readBet(long long balance) {
    long long bet;
    while (true) {
        std::cout << "Enter your virtual coin bet (1-" << balance << "): ";
        if (std::cin >> bet && bet >= 1 && bet <= balance) return bet;
        std::cin.clear();
        std::cin.ignore(std::numeric_limits<std::streamsize>::max(), '\n');
        std::cout << "Invalid bet.\n";
    }
}

int main() {
    std::cout << "=== Virtual Coin Arena ===\n";
    std::cout << "No real money or prizes. This is a free simulation.\n\n";

    long long balance = 100;
    std::mt19937 random(static_cast<unsigned>(
        std::chrono::steady_clock::now().time_since_epoch().count()));

    while (balance > 0) {
        std::cout << "Balance: " << balance << " virtual coins\n";
        std::cout << "1. Flip a coin (2x payout)\n";
        std::cout << "2. Roll a die (roll 5 or 6 pays 3x)\n";
        std::cout << "3. Reset balance\n";
        std::cout << "4. Leave\n";
        std::cout << "Choose: ";

        int choice = readChoice();
        if (choice == 4) break;

        if (choice == 3) {
            balance = 100;
            std::cout << "Balance reset to 100 virtual coins.\n\n";
            continue;
        }

        if (choice != 1 && choice != 2) {
            std::cout << "Invalid choice.\n\n";
            continue;
        }

        long long bet = readBet(balance);

        if (choice == 1) {
            std::uniform_int_distribution<int> coin(0, 1);
            int result = coin(random);
            std::cout << "The coin is " << (result == 0 ? "HEADS" : "TAILS") << "!\n";

            std::cout << "Call heads (0) or tails (1): ";
            int call;
            while (!(std::cin >> call) || (call != 0 && call != 1)) {
                std::cin.clear();
                std::cin.ignore(std::numeric_limits<std::streamsize>::max(), '\n');
                std::cout << "Enter 0 for heads or 1 for tails: ";
            }

            if (call == result) {
                balance += bet;
                std::cout << "You won " << bet << " virtual coins!\n";
            } else {
                balance -= bet;
                std::cout << "You lost " << bet << " virtual coins.\n";
            }
        } else {
            std::uniform_int_distribution<int> die(1, 6);
            int result = die(random);
            std::cout << "The die rolls " << result << "!\n";

            if (result >= 5) {
                long long payout = bet * 2;
                balance += payout;
                std::cout << "You won " << payout << " virtual coins!\n";
            } else {
                balance -= bet;
                std::cout << "You lost " << bet << " virtual coins.\n";
            }
        }

        std::cout << '\n';
    }

    if (balance == 0) {
        std::cout << "No virtual coins left. Choose reset to play again.\n";
    }

    std::cout << "Final balance: " << balance << " virtual coins\n";
    std::cout << "Thanks for playing!\n";
    return 0;
}
