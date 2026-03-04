    package com.mycompany.supportcenterdaniel;
        import java.util.PriorityQueue;
        import java.util.Comparator;

    public class SupportCenterDaniel{
        static class Ticket{
            int id;
            String cliente;
            int prioridad;
            long timestamp;
            String descripcion;

            Ticket(int id, String cliente, int prioridad, long timestamp, String descripcion){
                this.id = id;
                this.cliente = cliente;
                this.prioridad = prioridad;
                this.timestamp = timestamp;
                this.descripcion = descripcion;
            }

            @Override
            public String toString(){
                return ("ID: " + id + ", Nombre: " + cliente + ", Prioridad: " + prioridad + ", Orden de Llegada: " + timestamp + ", Descripción: " + descripcion);
            }
        }
        
        private PriorityQueue<Ticket> queue;

        public SupportCenterDaniel(){
                Comparator<Ticket> comparador = (a,b) -> {
                if(a.prioridad != b.prioridad){
                return Integer.compare(b.prioridad, a.prioridad); //Orden DESC
            }
                return Long.compare(a.timestamp, b.timestamp); //Orden ASC
            };
            queue = new PriorityQueue<>(comparador);
        }
        
        public void addTicket(Ticket t) {
        queue.add(t);
        }
        
        public Ticket nextTicket (){
            return queue.peek();
        }
        
        public Ticket attendTicket(){
            return queue.poll();
        }
        
        public int pendingCount(){
            return queue.size();
        }
        
        public boolean isEmpty(){
            return queue.isEmpty();
        }
    

        public static void main(String[] arg){
            SupportCenterDaniel sc = new SupportCenterDaniel();

            sc.addTicket(new Ticket(1, "Ana", 3, 100, "No puedo iniciar sesión"));
            sc.addTicket(new Ticket(2, "Luis", 5, 120, "Sistema caido"));
            sc.addTicket(new Ticket(3, "Marta", 5, 110, "Error de pagos"));
            sc.addTicket(new Ticket(4, "Pedro", 2, 130, "Consulta general"));
            sc.addTicket(new Ticket(5, "Sofía", 3, 90, "Cambio de contraseña"));

            System.out.println("Ejecución de tareas: ");
            while(!sc.isEmpty()){
                System.out.println("Ejecutando -> " + sc.attendTicket());
                if(!sc.isEmpty()){
                System.out.println("El siguiente en la fila es el ticket número: " + sc.nextTicket().id);
                System.out.println("Tickets pendientes: " + sc.pendingCount());
                }else{
                    System.out.println("Ya no hay más tickets en la cola");
                            }
            }
        }

    }