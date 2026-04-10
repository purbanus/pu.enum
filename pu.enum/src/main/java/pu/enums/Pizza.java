package pu.enums;

public class Pizza {

private PizzaStatus status;

public PizzaStatus getStatus()
{
	return status;
}

public void setStatus( PizzaStatus aStatus )
{
	status = aStatus;
}

public boolean isDeliverable() {
    return getStatus().isReady();
}

public void printTimeToDeliver() {
    System.out.println("Time to delivery is " + getStatus().getTimeToDelivery());
}


}
