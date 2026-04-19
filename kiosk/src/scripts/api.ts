import { KITCHEN_HOST, KITCHEN_PORT } from "astro:env/client";
import type { Order } from "./types";


const URL = `http://${KITCHEN_HOST}:${KITCHEN_PORT}/api/v1`;

export async function sendOrder(order: Order): Promise<Response> {
    return fetch(`${URL}/order`, {
        method: "POST",
        headers: {
            "Content-type": "application/json",
        },
        body: JSON.stringify(order),
    });
}

export async function getFoodItems(): Promise<Response> {
    return fetch(`${URL}/getMenu`);
}

export async function getOrderStatus(id: number): Promise<Response> {
    return fetch(`${URL}/orderStatus?` + new URLSearchParams({ id: id.toString() }));
}

