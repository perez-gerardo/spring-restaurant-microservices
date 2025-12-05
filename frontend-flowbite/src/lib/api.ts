// API configuration for Spring Boot backend
export const API_URL = 'http://localhost:8081/api';

// Microservicio de Inventario
export const INVENTORY_API_URL = 'http://localhost:8083/api/inventory';

export async function fetchStats() {
  try {
    const response = await fetch(`${API_URL}/dashboard/stats`, {
      credentials: 'include'
    });
    if (response.ok) {
      return await response.json();
    }
  } catch (error) {
    console.error('Error fetching stats:', error);
  }
  return {
    totalClientes: 0,
    totalVentas: 0,
    totalPlatos: 0,
    pedidosPendientes: 0
  };
}

export async function fetchClientes() {
  try {
    const response = await fetch(`${API_URL}/clientes`, {
      credentials: 'include'
    });
    if (response.ok) {
      return await response.json();
    }
  } catch (error) {
    console.error('Error fetching clientes:', error);
  }
  return [];
}

export async function fetchMesas() {
  try {
    const response = await fetch(`${API_URL}/mesas`, {
      credentials: 'include'
    });
    if (response.ok) {
      return await response.json();
    }
  } catch (error) {
    console.error('Error fetching mesas:', error);
  }
  return [];
}

export async function fetchPlatos() {
  try {
    const response = await fetch(`${API_URL}/platos`, {
      credentials: 'include'
    });
    if (response.ok) {
      return await response.json();
    }
  } catch (error) {
    console.error('Error fetching platos:', error);
  }
  return [];
}

export async function fetchPedidos() {
  try {
    const response = await fetch(`${API_URL}/pedidos`, {
      credentials: 'include'
    });
    if (response.ok) {
      return await response.json();
    }
  } catch (error) {
    console.error('Error fetching pedidos:', error);
  }
  return [];
}

export async function fetchFacturas() {
  try {
    const response = await fetch(`${API_URL}/facturas`, {
      credentials: 'include'
    });
    if (response.ok) {
      return await response.json();
    }
  } catch (error) {
    console.error('Error fetching facturas:', error);
  }
  return [];
}

export async function fetchInsumos() {
  try {
    // Usar el microservicio de inventario
    const response = await fetch(`${INVENTORY_API_URL}/insumos`, {
      credentials: 'include'
    });
    if (response.ok) {
      return await response.json();
    }
  } catch (error) {
    console.error('Error fetching insumos:', error);
    // Fallback al backend principal si el microservicio no está disponible
    try {
      const fallbackResponse = await fetch(`${API_URL}/insumos`, {
        credentials: 'include'
      });
      if (fallbackResponse.ok) {
        return await fallbackResponse.json();
      }
    } catch (fallbackError) {
      console.error('Error en fallback:', fallbackError);
    }
  }
  return [];
}

// Re-exportar desde auth.ts para mantener compatibilidad
export { getCurrentUser } from './auth.js';



