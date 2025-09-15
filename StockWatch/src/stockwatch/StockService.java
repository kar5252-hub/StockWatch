package stockwatch;


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public class StockService {
    private List<Stock> watchlist = new ArrayList<>();
    private static final String API_KEY = "API Key"; 

    public List<Stock> getWatchlist() {
        return watchlist;
    }

    @SuppressWarnings("deprecation")
	public Stock searchStock(String symbol) {
        try {
            String apiUrl = "https://www.alphavantage.co/query?function=GLOBAL_QUOTE&symbol="
                    + symbol + "&apikey=" + API_KEY;
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                response.append(line);
            }
            in.close();

            JSONObject json = new JSONObject(response.toString());
            JSONObject quote = json.getJSONObject("Global Quote");

            String sym = quote.getString("01. symbol");
            double price = Double.parseDouble(quote.getString("05. price"));
            String name = sym.toUpperCase() + " Corp"; 

            return new Stock(sym, name, price);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void addToWatchlist(Stock stock) {
        if (stock != null) {
            watchlist.add(stock);
        }
    }

    public void removeFromWatchlist(int index) {
        if (index >= 0 && index < watchlist.size()) {
            watchlist.remove(index);
        }
    }
}
