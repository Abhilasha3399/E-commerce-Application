package com.ProductApi.productApi.Entity;



	import java.time.LocalDate;

	import org.hibernate.annotations.CreationTimestamp;
	import org.hibernate.annotations.UpdateTimestamp;


	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import jakarta.persistence.JoinColumn;
	import jakarta.persistence.ManyToOne;

	@Entity
	public class Order {
		@Id
		@GeneratedValue(strategy=GenerationType.IDENTITY)
		private Long orderId;
		private String orderTrackingNum;
		private String razorPayOrderId;
		private String razorPayPaymentId;
		private String email;
		private String orderStatus;
		private double totalprice;
		private Integer totalQuality;
		private LocalDate deliverDate;
		@CreationTimestamp
		private LocalDate dateCreated;
		
		@UpdateTimestamp
		private LocalDate lastUpdated;
		
		@ManyToOne
		@JoinColumn(name="customer_id")
		private Customer Customer;
		
		@ManyToOne
		@JoinColumn(name="address_id")
		private Address address;

		public Long getOrderId() {
			return orderId;
		}

		public void setOrderId(Long orderId) {
			this.orderId = orderId;
		}

		public String getOrderTrackingNum() {
			return orderTrackingNum;
		}

		public void setOrderTrackingNum(String orderTrackingNum) {
			this.orderTrackingNum = orderTrackingNum;
		}

		public String getRazorPayOrderId() {
			return razorPayOrderId;
		}

		public void setRazorPayOrderId(String razorPayOrderId) {
			this.razorPayOrderId = razorPayOrderId;
		}

		public String getRazorPayPaymentId() {
			return razorPayPaymentId;
		}

		public void setRazorPayPaymentId(String razorPayPaymentId) {
			this.razorPayPaymentId = razorPayPaymentId;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getOrderStatus() {
			return orderStatus;
		}

		public void setOrderStatus(String orderStatus) {
			this.orderStatus = orderStatus;
		}

		public double getTotalprice() {
			return totalprice;
		}

		public void setTotalprice(double totalprice) {
			this.totalprice = totalprice;
		}

		public Integer getTotalQuality() {
			return totalQuality;
		}

		public void setTotalQuality(Integer totalQuality) {
			this.totalQuality = totalQuality;
		}

		public LocalDate getDeliverDate() {
			return deliverDate;
		}

		public void setDeliverDate(LocalDate deliverDate) {
			this.deliverDate = deliverDate;
		}

		public LocalDate getDateCreated() {
			return dateCreated;
		}

		public void setDateCreated(LocalDate dateCreated) {
			this.dateCreated = dateCreated;
		}

		public LocalDate getLastUpdated() {
			return lastUpdated;
		}

		public void setLastUpdated(LocalDate lastUpdated) {
			this.lastUpdated = lastUpdated;
		}

		public Customer getCustomer() {
			return Customer;
		}

		public void setCustomer(Customer customer) {
			Customer = customer;
		}

		public Address getAddress() {
			return address;
		}

		public void setAddress(Address address) {
			this.address = address;
		}

		public Order() {
			super();
			// TODO Auto-generated constructor stub
		}
		
		
		

	}


