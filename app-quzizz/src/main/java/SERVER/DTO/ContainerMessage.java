package SERVER.DTO;

import javax.mail.Message;

public class ContainerMessage {

        private Message message;
        private String OTP;

        public ContainerMessage(Message message, String OTP) {
            this.message = message;
            this.OTP = OTP;
        }

        public Message getMessage() {
            return message;
        }

        public void setMessage(Message message) {
            this.message = message;
        }

        public String getOTP() {
            return OTP;
        }

        public void setOTP(String OTP) {
            this.OTP = OTP;
        }
}
