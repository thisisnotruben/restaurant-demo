import { number } from "astro:schema";

export type NavItem = {
    name: string;
    href: string;
};

export type FoodItem = {
    id: number;
    name: string;
    description: string;
    category: string;
    cost: string;
    preperationTime: number;
    preperationTimeSec_min: number;
    preperationTimeSec_max: number;
};

export type Order = {
    order: OrderItem[];
}

export type OrderItem = {
    foodId: number;
    quantity: number;
}

export type OrderReceived = {
    orderId: number;
}

export type OrderStatus = {
    orderId: number;
    status: string;
    foodStatus: FoodItemStatus[];
}

export type FoodItemStatus = {
    foodName: string;
    quantity: number;
    status: string;
}
