package array;

import java.util.Scanner;

public class Netflix {
	private int customerId;
	private String customerName;
	private double subscription;
	
	private static Scanner sc = new Scanner(System.in);
	
	private static Netflix nf[] = new Netflix[3];
	private static int count = 0;
	
	public Netflix() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Netflix(int customerId, String customerName, double subscription) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.subscription = subscription;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public double getSubscription() {
		return subscription;
	}

	public void setSubscription(double subscription) {
		this.subscription = subscription;
	}

	@Override
	public String toString() {
		return "Netflix [customerId=" + customerId + ", customerName=" + customerName + ", subscription=" + subscription
				+ "]";
	}
	
	public void acceptDetails() {
		System.out.println("Enter Customer ID:-");
		setCustomerId(sc.nextInt());
		
		System.out.println("Enter Customer Name:-");
		setCustomerName(sc.next());
		
		System.out.println("Enter Subscription Amount:-");
		setSubscription(sc.nextDouble());
	}
	
	public void showDetails() {
		System.out.println("Customer ID:-"+getCustomerId());
		System.out.println("Customer Name:-"+getCustomerName());
		System.out.println("Subscription:-"+getSubscription());
	}
	
	public static void enterCustomerDetails() {
		for(int i = 0; i < nf.length; i++) {
			nf[i] = new Netflix();
			nf[i].acceptDetails();
		}
	}
	
	public static void displayDetails() {
		int i = 0;
		while(i < nf.length) {
//			n[i].showDetails();
			System.out.println(nf[i]);
			i++;
		}
	}
	
	public static void sortCustomerBySubscription() {
		if (count == 0) {
            System.out.println("First Add Customer");
            return;
        }
		
		for(int i = 0; i < nf.length; i++) {
			for(int j = i + 1; j < nf.length; j++) {
				if(nf[i].getSubscription() < nf[j].getSubscription()) {
					Netflix emp = nf[i];
					nf[i] = nf[j];
					nf[j] = emp;
				}
			}
		}
		System.out.println("Sorted By Subscription (High to Low)");
	}
	
	public static void addCustomer() {
		if(count == 10) {
			System.out.println("Customer Array is Full");
			return;
		}
		
		nf[count] = new Netflix();
		nf[count].acceptDetails();
		
		count++;
		
		System.out.println("Customer Added Successfully");
	}
	
	public static void searchCustomer() {
		if(count == 0) {
			System.out.println("First Add Customer");
			return;
		}
		
		System.out.println("Enter Customer ID:-");
		int id = sc.nextInt();
		
		for(int i = 0; i < count; i++) {
			if(nf[i].getCustomerId() == id) {
				System.out.println("Customer Found");
				nf[i].showDetails();
				return;
			}
		}
		System.out.println("Customer Not Found");
	}
	
	public static void updateCustomer() {
		if (count == 0) {
            System.out.println("First Add Customer");
            return;
        }

        System.out.println("Enter Customer Id to Update:-");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < count; i++) {

            if (nf[i].getCustomerId() == id) {

                System.out.println("Enter Updated Customer Details:-");
                nf[i].acceptDetails();

                System.out.println("Customer Updated Successfully");
                return;
            }
        }
        System.out.println("Customer Not Found");
	}
	
	public static void deleteCustomer() {
		if (count == 0) {
            System.out.println("First Add Customer");
            return;
        }

        System.out.println("Enter Customer Id to Delete:-");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {

            if (nf[i].getCustomerId() == id) {

                for (int j = i; j < count - 1; j++) {
                    nf[j] = nf[j + 1];
                }

                nf[count - 1] = null;
                count--;

                System.out.println("Customer Deleted Successfully");
                return;
            }
        }
        System.out.println("Customer Not Found");
	}
	
	public static void displayCustomerData() {

        if (count == 0) {
            System.out.println("First Add Customer");
            return;
        }

        int i = 0;

        while (i < count) {

            System.out.println(nf[i]);
            i++;
        }
    }
	
	public static void menu() {

        int choice;

        do {

            System.out.println("\n===== NETFLIX MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Search Customer");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Show All Customers");
            System.out.println("6. Sort By Subscription");
            System.out.println("7. Exit");

            System.out.println("Enter Your Choice:-");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                	addCustomer();
                    break;

                case 2:
                    searchCustomer();
                    break;

                case 3:
                    updateCustomer();
                    break;

                case 4:
                    deleteCustomer();
                    break;

                case 5:
                    displayCustomerData();
                    break;

                case 6:
                    sortCustomerBySubscription();
                    displayCustomerData();
                    break;

                case 7:
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 7);
    }
}
