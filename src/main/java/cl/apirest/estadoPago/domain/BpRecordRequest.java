package cl.apirest.estadoPago.domain;

public class BpRecordRequest {

    private String bpname;
    private String record_no;
    private String lineitem;

    public BpRecordRequest(String bpname, String recordNo, String lineitem) {
        this.bpname = bpname;
        this.record_no = recordNo;
        this.lineitem = lineitem;
    }

    public String getBpname() {
        return bpname;
    }

    public String getRecord_no() {
        return record_no;
    }

    public String getLineitem() {
        return lineitem;
    }
}
