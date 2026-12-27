class Solution {
    public List<String> subdomainVisits(String[] cpdomains) {
        Map<String, Integer> map = new HashMap<>();
        for (int i =0; i < cpdomains.length; i ++) {
            String[] parts = cpdomains[i].split(" ");
            int freq = Integer.parseInt(parts[0]);
            String domain = parts[1];
             map.put(domain, map.getOrDefault(domain, 0) + freq);
            for (int j = 0; j < domain.length(); j ++) {
                if (domain.charAt(j) == '.' ) {
                    map.put(domain.substring(j + 1), map.getOrDefault(domain.substring(j + 1), 0) + freq);
                }
            }

        
            }

        
        List<String> res = new ArrayList<>();
        for (Map.Entry <String, Integer> entry: map.entrySet()) {
            String subdomain = entry.getKey();
            int freq = entry.getValue();
            res.add(freq+ " " + subdomain);
        }

        return res;
        
    }
}