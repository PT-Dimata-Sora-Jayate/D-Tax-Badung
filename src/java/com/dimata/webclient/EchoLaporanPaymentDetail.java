package com.dimata.webclient;

import com.dimata.dtaxintegration.entity.inquery.Payment;
import com.dimata.dtaxintegration.entity.laporan.LaporanPayment;
import com.dimata.dtaxintegration.session.DTaxIntegrationManagerPaymentPbb;
import java.io.ByteArrayOutputStream;
import java.util.Vector;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.MimeHeaders;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPElement;
import javax.xml.soap.SOAPEnvelope;
import javax.xml.soap.SOAPMessage;
import javax.xml.soap.SOAPPart;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMResult;
import org.apache.commons.lang.StringUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class EchoLaporanPaymentDetail {

    static {
        System.setProperty("sun.net.client.defaultConnectTimeout", "30000");
        System.setProperty("sun.net.client.defaultReadTimeout", "100000");
    }

    public Vector getListPaymentDetailPBB(LaporanPayment laporanPayment) {
        String resp_code = new String();
        String resp_message = new String();
        Vector listPayment = new Vector();
        DTaxIntegrationManagerPaymentPbb dtaxPaymentManager = new DTaxIntegrationManagerPaymentPbb();

        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            String url = AppSetting.IP_BANK_BPD;
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(laporanPayment), url);
//         soapResponse.writeTo(System.out);
//         if (!resp_code.equals("00") && !resp_code.equals("")) {
//            DTaxIntegrationManagerPaymentPbb.erorStatus = dtaxPaymentManager.getErorStatus() + "<br>" + resp_code + " " + resp_message;
//         }

            soapResponse.writeTo(out);
            String raw_respon = new String(out.toByteArray());
//         System.out.println("SOAP Respon = " + raw_respon);
            resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
            resp_message = StringUtils.substringBetween(raw_respon, "<Table>", "</Table>");
            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = " + resp_code);
            System.out.println("Respone Message = " + resp_message);
            System.out.println("=============================================");
            Source sourceContent = soapResponse.getSOAPPart().getContent();
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            DOMResult result = new DOMResult();
            transformer.transform(sourceContent, result);
            Document doc = (Document) result.getNode();
            String tag = "Table";
            String attr = "diffgr:id";
            String attrValue = "Table1";
            NodeList list = doc.getElementsByTagName("Table");
            Element tableNode = null;
            int count = 0;

            for (int i = 0; i < list.getLength(); ++i) {
                Payment payment = new Payment();
                ++count;
                tableNode = (Element) list.item(i);
                String childId = "id";
                Node nodeId = tableNode.getElementsByTagName(childId).item(0);
                String id = nodeId.getTextContent();
                String childInstansi = "instansi";
                Node nodeInstansi = tableNode.getElementsByTagName(childInstansi).item(0);
                String instansi = nodeInstansi.getTextContent();
                String childNoId = "no_id";
                Node nodeNoId = tableNode.getElementsByTagName(childNoId).item(0);
                String no_id = nodeNoId.getTextContent();
                String childNama = "nama";
                Node nodeNama = tableNode.getElementsByTagName(childNama).item(0);
                String nama = nodeNama.getTextContent();
                String childTagihan = "tagihan";
                Node nodeTagihan = tableNode.getElementsByTagName(childTagihan).item(0);
                String tagihan = nodeTagihan.getTextContent();
                String childKetTagihanLain = "ket_tagihan_lain";
                Node nodeKetTagihanLain = tableNode.getElementsByTagName(childKetTagihanLain).item(0);
                String ketTagihanLain = nodeKetTagihanLain.getTextContent();
                String childTagihanLain = "tagihan_lain";
                Node nodeTagihanLain = tableNode.getElementsByTagName(childTagihanLain).item(0);
                String tagihanLain = nodeTagihanLain.getTextContent();
                String childBiaya = "biaya_adm";
                Node nodeBiaya = tableNode.getElementsByTagName(childBiaya).item(0);
                String biaya = nodeBiaya.getTextContent();
                String childNpwp = "NPWP";
                Node nodeNpwp = tableNode.getElementsByTagName(childNpwp).item(0);
                String npwp = nodeNpwp.getTextContent();
                String childAlamatWp = "AlamatWP";
                Node nodeAlamatWp = tableNode.getElementsByTagName(childAlamatWp).item(0);
                String alamatWp = nodeAlamatWp.getTextContent();
                String childLetakObjekPajak = "LetakObjekPajak";
                Node nodeLetakObjekPajak = tableNode.getElementsByTagName(childLetakObjekPajak).item(0);
                String letakObjekPajak = nodeLetakObjekPajak.getTextContent();
                String childTahun = "Tahun";
                Node nodeTahun = tableNode.getElementsByTagName(childTahun).item(0);
                String tahun = nodeTahun.getTextContent();
                String childTglJatuhTempo = "TglJatuhTempo";
                Node nodeTglJatuhTempo = tableNode.getElementsByTagName(childTglJatuhTempo).item(0);
                String jatuhTempo = nodeTglJatuhTempo.getTextContent();
                String childLuasBumi = "LuasBumi";
                Node nodeLuasBumi = tableNode.getElementsByTagName(childLuasBumi).item(0);
                String luasBumi = nodeLuasBumi.getTextContent();
                String childLuasBangunan = "LuasBangunan";
                Node nodeLuasBangunan = tableNode.getElementsByTagName(childLuasBangunan).item(0);
                String luasBangunan = nodeLuasBangunan.getTextContent();
                String childNJOPBumi = "NJOPBumi";
                Node nodeNJOPBumi = tableNode.getElementsByTagName(childNJOPBumi).item(0);
                String nJOPBumi = nodeNJOPBumi.getTextContent();
                String childNJOPBangunan = "NJOPBangunan";
                Node nodechildNJOPBangunan = tableNode.getElementsByTagName(childNJOPBangunan).item(0);
                String nJOPBangunan = nodechildNJOPBangunan.getTextContent();
                String childNJOPTKP = "NJOPTKP";
                Node nodeNJOPTKP = tableNode.getElementsByTagName(childNJOPTKP).item(0);
                String nJOPTKP = nodeNJOPTKP.getTextContent();
                String childDenda = "Denda";
                Node nodeDenda = tableNode.getElementsByTagName(childDenda).item(0);
                String denda = nodeDenda.getTextContent();
                String childFormula = "Formula";
                Node nodeFormula = tableNode.getElementsByTagName(childFormula).item(0);
                String formula = nodeFormula.getTextContent();
                String childTerbilang = "Terbilang";
                Node nodeTerbilang = tableNode.getElementsByTagName(childTerbilang).item(0);
                String terbilang = nodeTerbilang.getTextContent();
                String childval_entri_1_tagihan_lain = "val_entri_1_tagihan_lain";
                Node nodechildval_entri_1_tagihan_lain = tableNode.getElementsByTagName(childval_entri_1_tagihan_lain).item(0);
                String val_entri_1_tagihan_lain = nodechildval_entri_1_tagihan_lain.getTextContent();
                String childTgl = "tgl_tx";
                Node nodeTgl = tableNode.getElementsByTagName(childTgl).item(0);
                String tgl_tx = nodeTgl.getTextContent();
                String childsts_bayar = "sts_bayar";
                Node nodests_bayar = tableNode.getElementsByTagName(childsts_bayar).item(0);
                String sts_bayar = nodests_bayar.getTextContent();
                String childkd_cab = "kd_cab";
                Node nodekd_cab = tableNode.getElementsByTagName(childkd_cab).item(0);
                String kd_cab = nodekd_cab.getTextContent();
                String childkd_user = "kd_user";
                Node nodekd_user = tableNode.getElementsByTagName(childkd_user).item(0);
                String kd_user = nodekd_user.getTextContent();
                String childStatus = "sts_reversal";
                Node nodeStatus = tableNode.getElementsByTagName(childStatus).item(0);
                String sts_reversal = nodeStatus.getTextContent();
                payment.setId(id);
                payment.setInstansi(instansi);
                payment.setNoId(no_id);
                payment.setNama(nama);
                payment.setTagihan(tagihan);
                payment.setKetTagihan(ketTagihanLain);
                payment.setTagihanLain(tagihanLain);
                payment.setBiayaAdm(biaya);
                payment.setNpwp(npwp);
                payment.setAlamatWp(alamatWp);
                payment.setLetakObjectPajak(letakObjekPajak);
                payment.setTahun(tahun);
                payment.setTglJatuhTempo(jatuhTempo);
                payment.setLuasBumi(luasBumi);
                payment.setLuasBangunan(luasBangunan);
                payment.setNjopBumi(nJOPBumi);
                payment.setNjopBangunan(nJOPBangunan);
                payment.setNjopTKP(nJOPTKP);
                payment.setDenda(denda);
                payment.setFormula(formula);
                payment.setTerbilang(terbilang);
                payment.setValEntri1TagihanLain(val_entri_1_tagihan_lain);
                payment.setTglTx(tgl_tx);
                payment.setStsBayar(sts_bayar);
                payment.setKdCab(kd_cab);
                payment.setKdUser(kd_user);
                payment.setStsReversal(sts_reversal);
                listPayment.add(payment);
            }
        } catch (Exception ex) {
            DTaxIntegrationManagerPaymentPbb.erorStatus = dtaxPaymentManager.getErorStatus() + "<br> Tidak Dapat Mengambil Data Payment";
            ex.printStackTrace();
        }

        return listPayment;
    }

    public Vector getListPaymentDetailBPHTB(LaporanPayment laporanPayment) {
        new String();
        new String();
        Vector listPayment = new Vector();

        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            String url = AppSetting.IP_BANK_BPD;
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(laporanPayment), url);
//         soapResponse.writeTo(System.out);
            soapResponse.writeTo(out);
            String raw_respon = new String(out.toByteArray());
//         System.out.println("SOAP Respon = " + raw_respon);
            String resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
            String resp_message = StringUtils.substringBetween(raw_respon, "<Table>", "</Table>");
            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = " + resp_code);
            System.out.println("Respone Message = " + resp_message);
            System.out.println("=============================================");
            Source sourceContent = soapResponse.getSOAPPart().getContent();
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            DOMResult result = new DOMResult();
            transformer.transform(sourceContent, result);
            Document doc = (Document) result.getNode();
            String tag = "Table";
            String attr = "diffgr:id";
            String attrValue = "Table1";
            NodeList list = doc.getElementsByTagName("Table");
            Element tableNode = null;
            int count = 0;

            for (int i = 0; i < list.getLength(); ++i) {
                Payment payment = new Payment();
                ++count;
                tableNode = (Element) list.item(i);
                String childId = "id";
                Node nodeId = tableNode.getElementsByTagName(childId).item(0);
                String id = nodeId.getTextContent();
                String childInstansi = "instansi";
                Node nodeInstansi = tableNode.getElementsByTagName(childInstansi).item(0);
                String instansi = nodeInstansi.getTextContent();
                String childNoId = "no_id";
                Node nodeNoId = tableNode.getElementsByTagName(childNoId).item(0);
                String no_id = nodeNoId.getTextContent();
                String childNama = "nama";
                Node nodeNama = tableNode.getElementsByTagName(childNama).item(0);
                String nama = nodeNama.getTextContent();
                String childTagihan = "tagihan";
                Node nodeTagihan = tableNode.getElementsByTagName(childTagihan).item(0);
                String tagihan = nodeTagihan.getTextContent();
                String childKetTagihanLain = "ket_tagihan_lain";
                Node nodeKetTagihanLain = tableNode.getElementsByTagName(childKetTagihanLain).item(0);
                String ketTagihanLain = nodeKetTagihanLain.getTextContent();
                String childTagihanLain = "tagihan_lain";
                Node nodeTagihanLain = tableNode.getElementsByTagName(childTagihanLain).item(0);
                String tagihanLain = nodeTagihanLain.getTextContent();
                String childBiaya = "biaya_adm";
                Node nodeBiaya = tableNode.getElementsByTagName(childBiaya).item(0);
                String biaya = nodeBiaya.getTextContent();
                String childNOP = "NOP";
                Node nodeNOP = tableNode.getElementsByTagName(childNOP).item(0);
                String NOP = nodeNOP.getTextContent();
                String childval_entri_1_tagihan_lain = "val_entri_1_tagihan_lain";
                Node nodechildval_entri_1_tagihan_lain = tableNode.getElementsByTagName(childval_entri_1_tagihan_lain).item(0);
                String val_entri_1_tagihan_lain = nodechildval_entri_1_tagihan_lain.getTextContent();
                String childTgl = "tgl_tx";
                Node nodeTgl = tableNode.getElementsByTagName(childTgl).item(0);
                String tgl_tx = nodeTgl.getTextContent();
                String childsts_bayar = "sts_bayar";
                Node nodests_bayar = tableNode.getElementsByTagName(childsts_bayar).item(0);
                String sts_bayar = nodests_bayar.getTextContent();
                String childkd_cab = "kd_cab";
                Node nodekd_cab = tableNode.getElementsByTagName(childkd_cab).item(0);
                String kd_cab = nodekd_cab.getTextContent();
                String childkd_user = "kd_user";
                Node nodekd_user = tableNode.getElementsByTagName(childkd_user).item(0);
                String kd_user = nodekd_user.getTextContent();
                String childStatus = "sts_reversal";
                Node nodeStatus = tableNode.getElementsByTagName(childStatus).item(0);
                String sts_reversal = nodeStatus.getTextContent();
                payment.setId(id);
                payment.setInstansi(instansi);
                payment.setNoId(no_id);
                payment.setNama(nama);
                payment.setTagihan(tagihan);
                payment.setKetTagihan(ketTagihanLain);
                payment.setTagihanLain(tagihanLain);
                payment.setBiayaAdm(biaya);
                payment.setValEntri1TagihanLain(val_entri_1_tagihan_lain);
                payment.setTglTx(tgl_tx);
                payment.setStsBayar(sts_bayar);
                payment.setKdCab(kd_cab);
                payment.setKdUser(kd_user);
                payment.setStsReversal(sts_reversal);
                payment.setNOP(NOP);
                listPayment.add(payment);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return listPayment;
    }

    public Vector getListPaymentDetailIprotax(LaporanPayment laporanPayment) {
        new String();
        new String();
        Vector listPayment = new Vector();

        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            String url = AppSetting.IP_BANK_BPD;
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(laporanPayment), url);
//            soapResponse.writeTo(System.out);
            soapResponse.writeTo(out);
            String raw_respon = new String(out.toByteArray());
//            System.out.println("SOAP Respon = " + raw_respon);
            String resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
            String resp_message = StringUtils.substringBetween(raw_respon, "<Table>", "</Table>");
            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = " + resp_code);
            System.out.println("Respone Message = " + resp_message);
            System.out.println("=============================================");
            Source sourceContent = soapResponse.getSOAPPart().getContent();
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            DOMResult result = new DOMResult();
            transformer.transform(sourceContent, result);
            Document doc = (Document) result.getNode();
            String tag = "Table";
            String attr = "diffgr:id";
            String attrValue = "Table1";
            NodeList list = doc.getElementsByTagName("Table");
            Element tableNode = null;
            int count = 0;

            for (int i = 0; i < list.getLength(); ++i) {
                Payment payment = new Payment();
                ++count;
                tableNode = (Element) list.item(i);
                String childId = "id";
                Node nodeId = tableNode.getElementsByTagName(childId).item(0);
                String id = nodeId.getTextContent();
                String childInstansi = "instansi";
                Node nodeInstansi = tableNode.getElementsByTagName(childInstansi).item(0);
                String instansi = nodeInstansi.getTextContent();
                String childNoId = "no_id";
                Node nodeNoId = tableNode.getElementsByTagName(childNoId).item(0);
                String no_id = nodeNoId.getTextContent();
                String childNama = "nama";
                Node nodeNama = tableNode.getElementsByTagName(childNama).item(0);
                String nama = nodeNama.getTextContent();
                String childTagihan = "tagihan";
                Node nodeTagihan = tableNode.getElementsByTagName(childTagihan).item(0);
                String tagihan = nodeTagihan.getTextContent();
                String childKetTagihanLain = "ket_tagihan_lain";
                Node nodeKetTagihanLain = tableNode.getElementsByTagName(childKetTagihanLain).item(0);
                String ketTagihanLain = nodeKetTagihanLain.getTextContent();
                String childTagihanLain = "tagihan_lain";
                Node nodeTagihanLain = tableNode.getElementsByTagName(childTagihanLain).item(0);
                String tagihanLain = nodeTagihanLain.getTextContent();
                String childBiaya = "biaya_adm";
                Node nodeBiaya = tableNode.getElementsByTagName(childBiaya).item(0);
                String biaya = nodeBiaya.getTextContent();
                String childNOP = "NOP";
                Node nodeNOP = tableNode.getElementsByTagName(childNOP).item(0);
                String NOP = nodeNOP.getTextContent();
                String childPPAT = "PPAT";
                Node nodePPAT = tableNode.getElementsByTagName(childPPAT).item(0);
                String LetakPPAT = nodePPAT.getTextContent();
                String childval_entri_1_tagihan_lain = "val_entri_1_tagihan_lain";
                Node nodechildval_entri_1_tagihan_lain = tableNode.getElementsByTagName(childval_entri_1_tagihan_lain).item(0);
                String val_entri_1_tagihan_lain = nodechildval_entri_1_tagihan_lain.getTextContent();
                String childTgl = "tgl_tx";
                Node nodeTgl = tableNode.getElementsByTagName(childTgl).item(0);
                String tgl_tx = nodeTgl.getTextContent();
                String childsts_bayar = "sts_bayar";
                Node nodests_bayar = tableNode.getElementsByTagName(childsts_bayar).item(0);
                String sts_bayar = nodests_bayar.getTextContent();
                String childkd_cab = "kd_cab";
                Node nodekd_cab = tableNode.getElementsByTagName(childkd_cab).item(0);
                String kd_cab = nodekd_cab.getTextContent();
                String childkd_user = "kd_user";
                Node nodekd_user = tableNode.getElementsByTagName(childkd_user).item(0);
                String kd_user = nodekd_user.getTextContent();
                String childStatus = "sts_reversal";
                Node nodeStatus = tableNode.getElementsByTagName(childStatus).item(0);
                String sts_reversal = nodeStatus.getTextContent();
                payment.setId(id);
                payment.setInstansi(instansi);
                payment.setNoId(no_id);
                payment.setNama(nama);
                payment.setTagihan(tagihan);
                payment.setKetTagihan(ketTagihanLain);
                payment.setTagihanLain(tagihanLain);
                payment.setBiayaAdm(biaya);
                payment.setValEntri1TagihanLain(val_entri_1_tagihan_lain);
                payment.setTglTx(tgl_tx);
                payment.setStsBayar(sts_bayar);
                payment.setKdCab(kd_cab);
                payment.setKdUser(kd_user);
                payment.setStsReversal(sts_reversal);
                payment.setNOP(NOP);
                listPayment.add(payment);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return listPayment;
    }

    public static SOAPMessage createSOAPRequest(LaporanPayment laporanPayment) throws Exception {
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "http://tempuri.org/";
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("example", serverURI);
        SOAPBody soapBody = envelope.getBody();
        SOAPElement soapBodyElem = soapBody.addChildElement("laporan_payment_detail", "example");
        SOAPElement soapBodyElem1 = soapBodyElem.addChildElement("sUser", "example");
        soapBodyElem1.addTextNode("" + laporanPayment.getsUser());
        SOAPElement soapBodyElem2 = soapBodyElem.addChildElement("sPassword", "example");
        soapBodyElem2.addTextNode("" + laporanPayment.getsPassword());
        SOAPElement soapBodyElem3 = soapBodyElem.addChildElement("sInstansi", "example");
        soapBodyElem3.addTextNode("" + laporanPayment.getsInstansi());
        SOAPElement soapBodyElem4 = soapBodyElem.addChildElement("sDate", "example");
        soapBodyElem4.addTextNode("" + laporanPayment.getsDate());
        MimeHeaders headers = soapMessage.getMimeHeaders();
        headers.addHeader("SOAPAction", serverURI + "laporan_payment_detail");
        soapMessage.saveChanges();
        System.out.print("n/Request SOAP Message: n/");
        soapMessage.writeTo(System.out);
        System.out.println();
        return soapMessage;
    }
}
