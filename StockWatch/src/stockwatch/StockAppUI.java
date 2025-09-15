package stockwatch;


import javax.swing.*;
import java.awt.*;

public class StockAppUI extends JFrame {
    private StockService service = new StockService();
    private DefaultListModel<String> listModel = new DefaultListModel<>();
    private JList<String> stockList = new JList<>(listModel);
    private JTextField searchField = new JTextField(10);

    public StockAppUI() {
        setTitle("StockWatch Lite");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Symbol:"));
        topPanel.add(searchField);
        JButton searchBtn = new JButton("Search & Add");
        topPanel.add(searchBtn);

        searchBtn.addActionListener(e -> {
            String symbol = searchField.getText().trim();
            if (!symbol.isEmpty()) {
                Stock stock = service.searchStock(symbol);
                if (stock != null) {
                    service.addToWatchlist(stock);
                    refreshList();
                } else {
                    JOptionPane.showMessageDialog(this, "Error fetching stock data.");
                }
                searchField.setText("");
            }
        });

        JButton removeBtn = new JButton("Remove Selected");
        removeBtn.addActionListener(e -> {
            int idx = stockList.getSelectedIndex();
            service.removeFromWatchlist(idx);
            refreshList();
        });

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(stockList), BorderLayout.CENTER);
        add(removeBtn, BorderLayout.SOUTH);
    }

    private void refreshList() {
        listModel.clear();
        for (Stock s : service.getWatchlist()) {
            listModel.addElement(s.toString());
        }
    }
}