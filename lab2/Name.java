// Задание 1.3 - Имя (Фамилия, Имя, Отчество)
public class Name {
    private String familiya;
    private String imya;
    private String otchestvo;

    public Name(String familiya, String imya, String otchestvo) {
        this.familiya = familiya;
        this.imya = imya;
        this.otchestvo = otchestvo;
    }

    public String getFamiliya() {
        return familiya;
    }

    public String getImya() {
        return imya;
    }

    public String getOtchestvo() {
        return otchestvo;
    }

    public String toString() {
        String result = "";
        if (familiya != null) {
            result = result + familiya + " ";
        }
        if (imya != null) {
            result = result + imya + " ";
        }
        if (otchestvo != null) {
            result = result + otchestvo + " ";
        }
        return result.trim();
    }
}
