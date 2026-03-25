package cl.bch.cloud.bff.gpav.srv.pgos.dtos;



public class MessageDTO {

        private String status;
        private String message;
        private Object body;

        private MessageDTO(MessageDTOBuilder builder) {
                this.status = builder.status;
                this.message = builder.message;
                this.body = builder.body;
        }

        public String getStatus() {
                return status;
        }

        public String getMessage() {
                return message;
        }
        public Object getBody() { return body;}

        public static class MessageDTOBuilder {

                private String status;
                private String message;
                private Object body;

                // Método estático para iniciar el builder
                public static MessageDTOBuilder builder() {
                        return new MessageDTOBuilder();
                }

                public MessageDTOBuilder status(String status) {
                        this.status = status;
                        return this;
                }

                public MessageDTOBuilder message(String message) {
                        this.message = message;
                        return this;
                }

                public MessageDTOBuilder body(Object body){
                        this.body = body;
                        return this;
                }

                public MessageDTO build() {
                        return new MessageDTO(this);
                }
        }
}